package till.edu.tong2so

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            Tong2SoApp()
        }
    }
}

@androidx.compose.runtime.Composable
fun Tong2SoApp() {

    var soThuNhat by remember {
        mutableStateOf("")
    }

    var soThuHai by remember {
        mutableStateOf("")
    }

    var ketQua by remember {
        mutableStateOf("")
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "TÍNH TỔNG 2 SỐ",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(30.dp))

        OutlinedTextField(
            value = soThuNhat,
            onValueChange = {
                soThuNhat = it
            },
            label = {
                Text("Số thứ nhất")
            },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(15.dp))

        OutlinedTextField(
            value = soThuHai,
            onValueChange = {
                soThuHai = it
            },
            label = {
                Text("Số thứ hai")
            },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(25.dp))

        Button(
            onClick = {

                if (soThuNhat.isNotEmpty() && soThuHai.isNotEmpty()) {

                    val a = soThuNhat.toDoubleOrNull()
                    val b = soThuHai.toDoubleOrNull()

                    if (a != null && b != null) {
                        ketQua = "Kết quả: ${a + b}"
                    } else {
                        ketQua = "Vui lòng nhập số hợp lệ!"
                    }

                } else {
                    ketQua = "Vui lòng nhập đủ 2 số!"
                }
            }
        ) {
            Text(
                text = "TÍNH TỔNG",
                fontSize = 18.sp
            )
        }

        Spacer(modifier = Modifier.height(25.dp))

        Text(
            text = ketQua,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )
    }
}