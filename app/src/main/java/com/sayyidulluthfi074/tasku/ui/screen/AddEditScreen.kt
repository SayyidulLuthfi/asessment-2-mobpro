package com.sayyidulluthfi074.tasku.ui.screen

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.sayyidulluthfi074.tasku.DateUtils
import com.sayyidulluthfi074.tasku.data.local.Task
import com.sayyidulluthfi074.tasku.viewmodel.TaskViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddEditScreen(
    taskId: Int = -1,
    onNavigateBack: () -> Unit,
    viewModel: TaskViewModel = hiltViewModel()
) {
    val context = LocalContext.current
    val selectedTask by viewModel.selectedTask.collectAsStateWithLifecycle()
    val isEditMode = taskId != -1

    var judul by remember { mutableStateOf("") }
    var mataKuliah by remember { mutableStateOf("") }
    var deadlineMillis by remember { mutableStateOf<Long?>(null) }
    var isSelesai by remember { mutableStateOf(false) }
    var showDatePicker by remember { mutableStateOf(false) }

    val datePickerState = rememberDatePickerState()

    LaunchedEffect(taskId) {
        if (isEditMode) {
            viewModel.getTaskById(taskId)
        }
    }

    LaunchedEffect(selectedTask) {
        selectedTask?.let { task ->
            judul = task.judul
            mataKuliah = task.mataKuliah
            deadlineMillis = task.deadline
            isSelesai = task.isSelesai
        }
    }

    if (showDatePicker) {
        DatePickerDialog(
            onDismissRequest = { showDatePicker = false },
            confirmButton = {
                TextButton(onClick = {
                    datePickerState.selectedDateMillis?.let {
                        deadlineMillis = it
                    }
                    showDatePicker = false
                }) {
                    Text("OK")
                }
            },
            dismissButton = {
                TextButton(onClick = { showDatePicker = false }) {
                    Text("Batal")
                }
            }
        ) {
            DatePicker(state = datePickerState)
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (isEditMode) "Edit Tugas" else "Tambah Tugas") },
                navigationIcon = {
                    IconButton(onClick = {
                        viewModel.clearSelectedTask()
                        onNavigateBack()
                    }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Kembali")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary,
                    navigationIconContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedTextField(
                value = judul,
                onValueChange = { judul = it },
                label = { Text("Judul Tugas") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            OutlinedTextField(
                value = mataKuliah,
                onValueChange = { mataKuliah = it },
                label = { Text("Mata Kuliah") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            // Deadline pakai DatePicker
            OutlinedTextField(
                value = deadlineMillis?.let { DateUtils.longToString(it) } ?: "",
                onValueChange = {},
                label = { Text("Deadline") },
                modifier = Modifier.fillMaxWidth(),
                readOnly = true,
                trailingIcon = {
                    IconButton(onClick = { showDatePicker = true }) {
                        Icon(Icons.Default.DateRange, contentDescription = "Pilih Tanggal")
                    }
                }
            )

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Checkbox(
                    checked = isSelesai,
                    onCheckedChange = { isSelesai = it }
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text("Tandai sebagai selesai")
            }

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = {
                    when {
                        judul.isBlank() -> {
                            Toast.makeText(context, "Judul tidak boleh kosong!", Toast.LENGTH_SHORT).show()
                        }
                        mataKuliah.isBlank() -> {
                            Toast.makeText(context, "Mata kuliah tidak boleh kosong!", Toast.LENGTH_SHORT).show()
                        }
                        deadlineMillis == null -> {
                            Toast.makeText(context, "Deadline belum dipilih!", Toast.LENGTH_SHORT).show()
                        }
                        else -> {
                            if (isEditMode && selectedTask != null) {
                                viewModel.updateTask(
                                    selectedTask!!.copy(
                                        judul = judul,
                                        mataKuliah = mataKuliah,
                                        deadline = deadlineMillis!!,
                                        isSelesai = isSelesai
                                    )
                                )
                                Toast.makeText(context, "Tugas berhasil diperbarui!", Toast.LENGTH_SHORT).show()
                            } else {
                                viewModel.insertTask(
                                    Task(
                                        judul = judul,
                                        mataKuliah = mataKuliah,
                                        deadline = deadlineMillis!!,
                                        isSelesai = isSelesai
                                    )
                                )
                                Toast.makeText(context, "Tugas berhasil ditambahkan!", Toast.LENGTH_SHORT).show()
                            }
                            viewModel.clearSelectedTask()
                            onNavigateBack()
                        }
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(if (isEditMode) "Simpan Perubahan" else "Tambah Tugas")
            }
        }
    }
}