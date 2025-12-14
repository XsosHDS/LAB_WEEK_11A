// settingsviewmodel
package id.ac.umn.vivohizkia.lab_week_11_a

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.launch

class SettingsViewModel(private val SettingsStore: SettingsStore) : ViewModel() {
    private val _textLiveData = MutableLiveData<String>()
    val textLiveData: LiveData<String> = _textLiveData

    init {
        viewModelScope.launch {
            SettingsStore.text.collect {
                _textLiveData.value = it
            }
        }
    }

    fun saveText(text: String) {
        viewModelScope.launch {
            SettingsStore.saveText(text)
        }
    }
}
