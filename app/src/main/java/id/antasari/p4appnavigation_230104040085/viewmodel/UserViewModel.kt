package id.antasari.p4appnavigation_230104040085.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class UserViewModel : ViewModel() {
    var name by mutableStateOf("")
    var nim by mutableStateOf("")

    fun updateUser(newName: String, newNim: String) {
        name = newName
        nim = newNim
    }

    fun clear() {
        name = ""
        nim = ""
    }
}
