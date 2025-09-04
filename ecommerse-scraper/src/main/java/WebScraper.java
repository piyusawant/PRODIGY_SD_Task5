import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.io.FileWriter;
import java.io.IOException;

public class WebScraper {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String url = "https://webscraper.io/test-sites/e-commerce/allinone/phones";
        String csvFile = "products.csv";

        try {
            // Fetch the HTML page
            Document doc = Jsoup.connect(url).get();

            // Select product elements
            Elements products = doc.select(".thumbnail");

            // Prepare CSV file
            FileWriter writer = new FileWriter(csvFile);
            writer.append("Product Name,Price,Rating\n");

            // Loop through products
            for (Element product : products) {
                String name = product.select(".title").attr("title");
                String price = product.select(".price").text();
                String rating = product.select(".ratings .rating").attr("data-rating"); // If available

                // Some pages have ratings in stars; fallback to text if data-rating is empty
                if (rating.isEmpty()) {
                    rating = product.select(".ratings p.pull-right").text();
                }

                // Write to CSV
                writer.append(name.replace(",", ""))
                      .append(",")
                      .append(price)
                      .append(",")
                      .append(rating)
                      .append("\n");
            }

            writer.flush();
            writer.close();

            System.out.println("Data scraped and saved to " + csvFile);

        } catch (IOException e) {
            e.printStackTrace();
        }
    
	}

}
