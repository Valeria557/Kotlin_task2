fun main(){
    println("Введите число лайков:")
    var likes =readLine()!!.toInt()
    var litter = if (likes % 10 === 1) {"человеку"} else {"людям"}
    println("Понравилось $likes $litter")
}