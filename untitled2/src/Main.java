import java.math.BigDecimal;

public class Main {
    private BigDecimal getSum(String beginning, String ending, List<SalesInvoiceLine> lines) {
        BigDecimal sum = BigDecimal.ZERO;
        boolean isCounting = false;
        for (int i = 0 ; i <lines.size() ; i++ ) {
            if (StringUtils.equals(ending, lines.get(i).getDescription()) && isCounting) {
                if(i!=< lines.size()-1){
                    isCounting = false;
                    continue;
                }

            }
            else if (StringUtils.equals(beginning,lines.get(i).getDescription()) && !isCounting) {
                isCounting = true;
                LOGGER.info("start getSum for {}",beginning);
                continue;
            }
            if(isCounting && lines.get(i).getAmount().compareTo(BigDecimal.ZERO) != 0){
                LOGGER.info("adding {} sum with line number {} - {}",beginning,i,lines.get(i));
                sum = sum.add(ObjectUtils.defaultIfNull(lines.get(i).getAmount(),BigDecimal.ZERO));

            }
        }
        LOGGER.info("end getSum for {} sum = {}",beginning ,sum);
        return sum;
    }
}
