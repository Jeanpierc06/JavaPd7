class Main {

	public static void main(String[] args) {
    	(new Main()).init();
	}

  void init(){

  }

  
 
}



//1 
void print(String s){
	System.out.println(s);
}

//2 
double FtoC(double F){
	return 5./9*(F-32);
}

//3
double sphereVolume(double radius){
	return 4/3. *Math.PI*Math.pow(radius,3);

}

//4
double coneVolume(double radius,double height){
	return 1/3.*MAth.PI*Math.pow(radius,2)*height;

}

//5 
double distance(double x1,
				double x2,
				double y1,
				double y2){

	return Math.sqrt( Math.power(x1-x2,2) +
					Math.power(y1-y2,2) );
}