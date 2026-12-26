package com.aramoney.app.presentation.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.ime
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.relocation.BringIntoViewRequester
import androidx.compose.foundation.relocation.bringIntoViewRequester
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.ChevronRight
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.aramoney.app.data.local.entity.CategoryEntity
import com.aramoney.app.data.local.entity.TransactionEntity
import com.aramoney.app.domain.usecase.AddTransactionUseCase
import com.aramoney.app.presentation.addtransaction.AddTransactionViewModel
import com.aramoney.app.presentation.theme.AraShape
import com.aramoney.app.presentation.theme.AraTheme
import com.aramoney.app.util.AmountInput
import com.aramoney.app.util.DateTimeUtil
import kotlinx.coroutines.delay

/**
 * Bottom sheet ubah transaksi. Memakai komponen & tata letak yang sama dengan Tambah Transaksi
 * (input dock nominal + numpad, kategori satu baris + dialog Semua, catatan collapse)
 * agar perilakunya identik.
 */
@OptIn(ExperimentalMaterial3Api::class, ExperimentalFoundationApi::class)
@Composable
fun EditTransactionSheet(
    transaction: TransactionEntity,
    categories: List<CategoryEntity>,
    onDismissRequest: () -> Unit,
    onSave: (TransactionEntity) -> Unit,
    onDelete: () -> Unit,
    modifier: Modifier = Modifier
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val haptic = LocalHapticFeedback.current
    val focusManager = LocalFocusManager.current

    var kind by remember(transaction) { mutableStateOf(TransactionKind.from(transaction.type)) }
    var rawAmount by remember(transaction) { mutableStateOf(transaction.amount.toLong().toString()) }
    var selectedCategoryId by remember(transaction) { mutableLongStateOf(transaction.categoryId) }
    var note by remember(transaction) { mutableStateOf(transaction.note ?: "") }
    var date by remember(transaction) { mutableStateOf(DateTimeUtil.epochMillisToLocalDate(transaction.timestamp)) }

    val isOlderThan24h = remember(transaction) { DateTimeUtil.isOlderThan24h(transaction.timestamp) }

    val filteredCategories = remember(categories, kind) {
        categories.filter { it.isExpense == (kind == TransactionKind.EXPENSE) }
    }

    // Jika kategori terpilih tidak cocok dengan tipe baru, pilih kategori pertama yang cocok
    if (filteredCategories.none { it.id == selectedCategoryId } && filteredCategories.isNotEmpty()) {
        selectedCategoryId = filteredCategories.first().id
    }

    val amountValue = AmountInput.toAmount(rawAmount)
    val newTimestamp = if (date == DateTimeUtil.epochMillisToLocalDate(transaction.timestamp)) {
        transaction.timestamp
    } else {
        // Pertahankan jam asli, tetapi jangan sampai melewati waktu sekarang saat dipindah ke hari ini
        minOf(DateTimeUtil.timestampFor(date, transaction.timestamp), System.currentTimeMillis())
    }
    val validationError = AddTransactionUseCase.validate(
        amount = amountValue,
        categoryId = selectedCategoryId,
        // Transaksi yang tanggalnya tidak diubah tidak perlu dicek "masa depan" (mis. jam perangkat sempat maju)
        timestamp = if (newTimestamp == transaction.timestamp) 0L else newTimestamp
    )
    val canSave = validationError == null

    val formScrollState = rememberScrollState()
    val density = LocalDensity.current
    val isImeVisible = WindowInsets.ime.getBottom(density) > 0

    // Catatan opsional dibuat collapse secara default agar form tetap ringkas
    var noteExpanded by remember(transaction) { mutableStateOf(false) }
    val noteFocusRequester = remember { FocusRequester() }
    val noteBringIntoView = remember { BringIntoViewRequester() }

    LaunchedEffect(noteExpanded) {
        if (noteExpanded) {
            delay(80)
            noteFocusRequester.requestFocus()
        }
    }

    LaunchedEffect(noteExpanded, isImeVisible) {
        if (noteExpanded && isImeVisible) {
            delay(150)
            noteBringIntoView.bringIntoView()
        }
    }

    ModalBottomSheet(
        onDismissRequest = onDismissRequest,
        sheetState = sheetState,
        shape = AraShape.sheet,
        containerColor = AraTheme.colors.surfaceElevated,
        modifier = modifier
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .imePadding()
                .padding(horizontal = 22.dp)
        ) {
            // 1. Header (tetap)
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Ubah Transaksi",
                        style = MaterialTheme.typography.titleLarge,
                        color = AraTheme.colors.textStrong
                    )
                    Text(
                        text = "Dicatat pada ${DateTimeUtil.formatTransactionDate(transaction.timestamp)}",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                IconButton(onClick = onDismissRequest) {
                    Icon(Icons.Rounded.Close, contentDescription = "Tutup", tint = AraTheme.colors.textStrong)
                }
            }

            // 2. Toggle jenis transaksi (tetap)
            TransactionKindToggle(selected = kind, onSelected = { kind = it })

            // 3. Area form pendukung yang dapat di-scroll: kategori, tanggal, catatan
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f, fill = false)
                    .padding(top = 10.dp)
                    .verticalScroll(formScrollState),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                if (isOlderThan24h) {
                    AraInlineBanner(text = "Transaksi ini dicatat lebih dari 24 jam lalu. Perubahan akan memengaruhi riwayat saldo.")
                }

                CategoryChipRowPicker(
                    categories = filteredCategories,
                    selectedId = selectedCategoryId,
                    onSelected = { selectedCategoryId = it }
                )

                TransactionDateSelector(selectedDate = date, onDateSelected = { date = it })

                // Catatan opsional (collapse by default)
                if (!noteExpanded) {
                    Surface(
                        onClick = { noteExpanded = true },
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 48.dp),
                        shape = AraShape.button,
                        color = AraTheme.colors.surfaceCard,
                        border = BorderStroke(1.dp, AraTheme.colors.border)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Edit,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(18.dp)
                            )
                            Text(
                                text = if (note.isNotBlank()) "Catatan: $note" else "Tambah catatan (opsional)",
                                style = MaterialTheme.typography.bodyMedium,
                                color = if (note.isNotBlank()) {
                                    AraTheme.colors.textStrong
                                } else {
                                    MaterialTheme.colorScheme.onSurfaceVariant
                                },
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier.weight(1f)
                            )
                            Icon(
                                imageVector = Icons.Rounded.ChevronRight,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                } else {
                    OutlinedTextField(
                        value = note,
                        onValueChange = { note = it.take(AddTransactionViewModel.MAX_NOTE_LENGTH) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .focusRequester(noteFocusRequester)
                            .bringIntoViewRequester(noteBringIntoView),
                        label = { Text("Catatan (opsional)") },
                        placeholder = { Text("Mis. boba taro") },
                        supportingText = {
                            Text("${note.length}/${AddTransactionViewModel.MAX_NOTE_LENGTH}")
                        },
                        trailingIcon = {
                            IconButton(onClick = {
                                focusManager.clearFocus()
                                noteExpanded = false
                            }) {
                                Icon(
                                    imageVector = Icons.Rounded.Check,
                                    contentDescription = "Selesai menulis catatan",
                                    tint = AraTheme.colors.accent
                                )
                            }
                        },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(
                            capitalization = KeyboardCapitalization.Sentences,
                            imeAction = ImeAction.Done
                        ),
                        keyboardActions = KeyboardActions(onDone = { focusManager.clearFocus() }),
                        shape = AraShape.button,
                        colors = araTextFieldColors()
                    )
                }

                Spacer(modifier = Modifier.height(2.dp))
            }

            // 4. Input dock tetap: nominal selalu terlihat tepat di atas numpad
            //    Disembunyikan sementara saat keyboard sistem (catatan) terbuka.
            AnimatedVisibility(visible = !isImeVisible) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 10.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    CompactAmountDisplay(rawAmount = rawAmount, kind = kind)

                    AraNumpad(
                        onKey = {
                            focusManager.clearFocus()
                            rawAmount = AmountInput.append(rawAmount, it)
                        },
                        onBackspace = {
                            focusManager.clearFocus()
                            rawAmount = AmountInput.backspace(rawAmount)
                        },
                        onClear = {
                            focusManager.clearFocus()
                            rawAmount = ""
                        }
                    )
                }
            }

            // 5. Sticky footer: Hapus & Simpan
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp, bottom = 10.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedButton(
                        onClick = onDelete,
                        shape = AraShape.button,
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = AraTheme.colors.danger),
                        border = BorderStroke(1.dp, AraTheme.colors.danger.copy(alpha = 0.6f)),
                        modifier = Modifier.heightIn(min = 52.dp)
                    ) {
                        Icon(Icons.Rounded.Delete, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.size(6.dp))
                        Text("Hapus")
                    }

                    AraPrimaryButton(
                        text = "Simpan",
                        onClick = {
                            haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                            onSave(
                                transaction.copy(
                                    amount = amountValue,
                                    type = kind.value,
                                    categoryId = selectedCategoryId,
                                    note = AddTransactionUseCase.normalizeNote(note),
                                    timestamp = newTimestamp
                                )
                            )
                        },
                        enabled = canSave,
                        modifier = Modifier.weight(1f)
                    )
                }
                if (validationError != null) {
                    Text(
                        text = validationError,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }
    }
}
