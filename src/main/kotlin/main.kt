fun main(){
   val tax = 0.75
   val taxMin = 35
   val amount = 1000

   val result = if (amount*tax/100<taxMin) taxMin else amount*tax/100

   println(result)

}