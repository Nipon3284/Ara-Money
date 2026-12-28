package com.aramoney.app.presentation.addtransaction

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
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SheetState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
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
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.aramoney.app.presentation.components.AraInlineBanner
import com.aramoney.app.presentation.components.AraNumpad
import com.aramoney.app.presentation.components.AraPrimaryButton
import com.aramoney.app.presentation.components.CategoryChipRowPicker
import com.aramoney.app.presentation.components.CompactAmountDisplay
import com.aramoney.app.presentation.components.QuickAmountChips
import com.aramoney.app.presentation.components.TransactionDateSelector
import com.aramoney.app.presentation.components.TransactionKind
import com.aramoney.app.presentation.components.TransactionKindToggle
import com.aramoney.app.presentation.components.araTextFieldColors
import com.aramoney.app.presentation.theme.AraShape
import com.aramoney.app.presentation.theme.AraTheme
import com.aramoney.app.util.DateTimeUtil
import kotlinx.coroutines.delay
import java.time.LocalDate

@OptIn(ExperimentalMaterial3Api::class, ExperimentalFoundationApi::class)
@Composable
fun AddTransactionSheet(
    onDismissRequest: () -> Unit,
    modifier: Modifier = Modifier,
    onSaved: (message: String) -> Unit = {},
    viewModel: AddTransactionViewModel = hiltViewModel(),
    sheetState: SheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val haptic = LocalHapticFeedback.current
    val focusManager = LocalFocusManager.current

    // ViewModel hidup sepanjang Activity: pastikan tanggal default selalu "hari ini" setiap sheet dibuka
    LaunchedEffect(Unit) {
        viewModel.onDateSelected(LocalDate.now())
    }

    // Jika berhasil tersimpan, tampilkan feedback, tutup modal bottom sheet dan reset
    LaunchedEffect(uiState.isSavedSuccess) {
        if (uiState.isSavedSuccess) {
            val label = TransactionKind.from(uiState.type).label
            val dateSuffix = if (uiState.date == LocalDate.now()) "" else " untuk ${DateTimeUtil.formatShortLocalDate(uiState.date)}"
            onSaved("$label ${uiState.formattedAmount} tersimpan$dateSuffix")
            viewModel.resetState()
            onDismissRequest()
        }
    }

    val close = {
        viewModel.resetState()
        onDismissRequest()
    }

    val formScrollState = rememberScrollState()
    val density = LocalDensity.current
    val isImeVisible = WindowInsets.ime.getBottom(density) > 0

    // Catatan opsional dibuat collapse secara default agar form tetap ringkas
    var noteExpanded by remember { mutableStateOf(false) }
    val noteFocusRequester = remember { FocusRequester() }
    val noteBringIntoView = remember { BringIntoViewRequester() }

    // Kembali ke atas area form saat berganti jenis transaksi
    LaunchedEffect(uiState.type) {
        formScrollState.scrollTo(0)
    }

    // Fokus otomatis ke field catatan saat dibuka
    LaunchedEffect(noteExpanded) {
        if (noteExpanded) {
            delay(80)
            noteFocusRequester.requestFocus()
        }
    }

    // Saat keyboard sistem terbuka, pastikan field catatan terlihat di atas keyboard
    LaunchedEffect(noteExpanded, isImeVisible) {
        if (noteExpanded && isImeVisible) {
            delay(150)
            noteBringIntoView.bringIntoView()
        }
    }

    // Alasan tombol Simpan nonaktif hanya ditampilkan bila nominal sudah diisi
    // (saat nominal masih 0, bar nominal sudah cukup jelas tanpa teks tambahan)
    val helperText = uiState.disabledReason?.takeIf { uiState.amount > 0.0 }

    ModalBottomSheet(
        onDismissRequest = close,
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
                Text(
                    text = "Catat Transaksi",
                    style = MaterialTheme.typography.titleLarge,
                    color = AraTheme.colors.textStrong,
                    modifier = Modifier.weight(1f)
                )
                IconButton(onClick = close) {
                    Icon(
                        imageVector = Icons.Rounded.Close,
                        contentDescription = "Tutup",
                        tint = AraTheme.colors.textStrong
                    )
                }
            }

            // 2. Toggle jenis transaksi (tetap)
            TransactionKindToggle(
                selected = TransactionKind.from(uiState.type),
                onSelected = { viewModel.setTransactionType(it.value) }
            )

            // 3. Area form pendukung yang dapat di-scroll: kategori, tanggal, catatan
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f, fill = false)
                    .padding(top = 10.dp)
                    .verticalScroll(formScrollState),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                CategoryChipRowPicker(
                    categories = uiState.categories,
                    selectedId = uiState.selectedCategoryId,
                    onSelected = { viewModel.onCategorySelected(it) }
                )

                TransactionDateSelector(
                    selectedDate = uiState.date,
                    onDateSelected = { viewModel.onDateSelected(it) }
                )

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
                                text = if (uiState.note.isNotBlank()) {
                                    "Catatan: ${uiState.note}"
                                } else {
                                    "Tambah catatan (opsional)"
                                },
                                style = MaterialTheme.typography.bodyMedium,
                                color = if (uiState.note.isNotBlank()) {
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
                        value = uiState.note,
                        onValueChange = { viewModel.onNoteChanged(it) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .focusRequester(noteFocusRequester)
                            .bringIntoViewRequester(noteBringIntoView),
                        label = { Text("Catatan (opsional)") },
                        placeholder = { Text("Mis. boba taro") },
                        supportingText = {
                            Text("${uiState.note.length}/${AddTransactionViewModel.MAX_NOTE_LENGTH}")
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

            // Banner error simpan tetap tampil walau keyboard catatan sedang terbuka
            if (uiState.errorMessage != null) {
                AraInlineBanner(
                    text = uiState.errorMessage!!,
                    isError = true,
                    modifier = Modifier.padding(top = 8.dp)
                )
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
                    CompactAmountDisplay(
                        rawAmount = uiState.rawAmountString,
                        kind = TransactionKind.from(uiState.type)
                    )

                    QuickAmountChips(
                        onQuickAdd = {
                            focusManager.clearFocus()
                            viewModel.onQuickAmountAdd(it)
                        }
                    )

                    AraNumpad(
                        onKey = {
                            focusManager.clearFocus()
                            viewModel.onDigitPressed(it)
                        },
                        onBackspace = {
                            focusManager.clearFocus()
                            viewModel.onBackspacePressed()
                        },
                        onClear = {
                            focusManager.clearFocus()
                            viewModel.onClearPressed()
                        }
                    )
                }
            }

            // 5. Tombol Simpan (sticky footer)
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp, bottom = 10.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                AraPrimaryButton(
                    text = "Simpan Transaksi",
                    onClick = {
                        haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                        viewModel.saveTransaction()
                    },
                    enabled = uiState.canSave,
                    isLoading = uiState.isSaving,
                    modifier = Modifier.fillMaxWidth()
                )
                helperText?.let {
                    Text(
                        text = it,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }
    }
}
