class CounterRepository {

    private var count=0

    fun getCount(): Int{

        return count

    }

    fun increment(): Int{

        count++
        return count
    }

}