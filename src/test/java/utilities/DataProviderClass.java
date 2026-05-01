package utilities;
import org.testng.annotations.DataProvider;
import java.util.List;

public class DataProviderClass {

    @DataProvider(name="amazonProducts")

    public Object[][] getProducts() throws Exception {

        String path = "amazon_assignment/src/test/resources/testdata/AmazonProduct.xlsx";

        List<String> products = ExcelReader.getProductData(path);

        Object[][] data = new Object[products.size()][1];

        for(int i=0;i<products.size();i++){
            data[i][0] = products.get(i);
        }

        return data;
    }
}