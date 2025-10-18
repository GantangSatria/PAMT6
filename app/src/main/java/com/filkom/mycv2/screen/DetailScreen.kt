package com.filkom.mycv2.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.filkom.mycv2.viewmodel.UserViewModel

@Composable
fun Detail(onDaftar: () -> Unit, viewModel: UserViewModel)
{
    Column (
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {
        Text(
            text = "DETAIL",
            modifier = Modifier
                .padding(10.dp)
                .fillMaxWidth(),
            textAlign = TextAlign.Center
        )
//        Text(
//            text = "NIM: 225150600000",fontSize = 14.sp,
//            modifier = Modifier.padding(vertical = 10.dp)
//        )
//        Text(
//            text = "Nama: Gantang Satria Yudha", fontSize = 14.sp,
//            modifier = Modifier.padding(vertical = 10.dp)
//        )
//        Text(
//            text = "Email: gantang610@student.ub.ac.id",fontSize = 14.sp,
//            modifier = Modifier.padding(vertical = 10.dp)
//        )
//        Text(
//            text = "Alamat: Malang",fontSize = 14.sp,
//            modifier = Modifier.padding(vertical = 10.dp)
//        )

        if (viewModel.nama.value.isNotEmpty()) {
            Text("NIM: ${viewModel.nim.value}", modifier = Modifier.padding(vertical = 10.dp))
            Text("Nama: ${viewModel.nama.value}", modifier = Modifier.padding(vertical = 10.dp))
            Text("Email: ${viewModel.email.value}", modifier = Modifier.padding(vertical = 10.dp))
            Text("Alamat: ${viewModel.alamat.value}", modifier = Modifier.padding(vertical = 10.dp))
        } else {
            Text("Login berhasil dengan email:")
            Text(viewModel.email.value)
        }

        Button (
            modifier = Modifier.align(Alignment.CenterHorizontally),
            onClick = onDaftar)
        {
            Text("DAFTAR")
        }
    }
}

//@Preview
//@Composable
//fun detailPreview() {
//    Detail({})
//}