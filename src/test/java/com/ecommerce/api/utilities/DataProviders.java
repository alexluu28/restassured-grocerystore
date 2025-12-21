package com.ecommerce.api.utilities;

import com.ecommerce.api.models.OrderRequest;
import org.testng.annotations.DataProvider;

import java.io.IOException;
import java.lang.reflect.Method;
import java.util.List;
import java.util.stream.Collectors;

public class DataProviders {
    // Base path to data folder
    private static final String DATA_PATH = System.getProperty("user.dir") + "//src//test//resources//data//";


    @DataProvider(name="orderDetails")
    public static Object[][] getOrderDetailsData(Method m) throws IOException { // 1. Pass 'Method m'
        // Read ALL data first
        List<OrderRequest> allData = JsonDataReader.getDataReader(DATA_PATH + "orderDetails.json", OrderRequest.class);

        // 2. Filter data: Keep only rows where JSON 'testCaseName' matches the Method Name
        List<OrderRequest> filteredData = allData.stream()
                .filter(data -> data.getTestCaseName().equalsIgnoreCase(m.getName()))
                .collect(Collectors.toList());

        // 3. Pass only the filtered list to the converter
        return convertListTo2DArray(filteredData);
    }

    //helper method
    public static Object[][] convertListTo2DArray(List<?> data){
        Object[][] testData = new Object[data.size()][1];

        for(int i=0; i< data.size(); i++){
            testData[i][0] = data.get(i);
        }
        return testData;
    }
}
