import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class CounterViewModel(private val repository: CounterRepository) : ViewModel() {

    private val _count = MutableLiveData<Int>()

    val count = _count

    init {
        _count.value = repository.getCount()
    }

    fun increaseCount(){

        _count.value = repository.increment()

    }

}