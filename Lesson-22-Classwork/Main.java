class Main {
  public static void main(String[] args) {
    (new Main()).init();
    String[] friends = {
      "thomas",
      "nick",
      "christopher",
      "anthony",
      "brandon"
    };
  }
  void print(Object o){ System.out.println(o);}
  void printt(Object o){ System.out.print(o);}

  void init(){
   
    double[] temperatures = {0, 20, 30, 100};

    double[] converted = convert(temperatures);

    for(double temp : converted){
      print(temp);
    }
  }

  double[] convert(double[] temperatures){
    double[] fahrenheit = new double[temperatures.length];

    for(int i = 0; i < temperatures.length; i++){
      fahrenheit[i] = celsiusToFarhenheit(temperatures[i]);
    }

    return fahrenheit;
  }

  }

  

  double celsiusToFarhenheit(double c){
        return c*9/5+32;
  }
}