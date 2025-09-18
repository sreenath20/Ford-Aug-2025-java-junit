public class CalculatorImpl implements Calculator{
    @Override
    public Integer add(Integer argument1, Integer argument2) {
        return argument1+argument2;
    }

    @Override
    public Integer sub(Integer argument1, Integer argument2) {
        return argument1-argument2;
    }

    @Override
    public Integer multiplication(Integer argument1, Integer argument2) {
        return argument1*argument2;
    }

    @Override
    public Integer div(Integer argument1, Integer argument2)throws Exception {
       if(argument2 == 0)
           throw new Exception("argument 2 cant be zero");
        return argument1/argument2;
    }
}
