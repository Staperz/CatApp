class Cat (private val name: String, private var age: Int, amount: Int) {


    var weight = 0
        set(newWeight) {
            if (newWeight >= 5){
                field = newWeight
            }
        }

    init{
        weight = amount
    }

    public fun walk(distance: Int) : Boolean
    {
        if(weight - distance >=5){
            weight -= distance
            return true
        }
        return false
    }

    public fun eat(amount: Int) : Boolean
    {
        if (weight + amount <= 20){
            weight += amount
            return true
        }
        return false
    }


    public override fun toString() : String {
        return "Name: $name Age: $age Weight: $weight"
    }
}
