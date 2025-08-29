package org.example.dayaop;

public interface Arithmetic {
    public  Double calc(Double a,Double b);
}

class Add implements Arithmetic{
    @Override
    public  Double calc(Double a, Double b){
        return a+b;
    }
}

class Sub implements Arithmetic{
    @Override
    public  Double calc(Double a, Double b){
        return a-b;
    }
}


class Mul implements Arithmetic{
    @Override
    public  Double calc(Double a, Double b){
        return a*b;
    }
}


class Div implements Arithmetic{
    @Override
    public  Double calc(Double a, Double b){
        return a/b;
    }
}
