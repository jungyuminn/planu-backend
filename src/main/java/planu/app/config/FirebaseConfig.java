package planu.app.config;

import com.google.cloud.storage.Bucket;
import com.google.firebase.cloud.StorageClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import javax.annotation.PostConstruct;
import com.google.auth.oauth2.GoogleCredentials;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import java.io.ByteArrayInputStream;
import java.io.IOException;

@Configuration
public class FirebaseConfig {

    @Value("${firebase.bucket}")
    private String bucket;

    @Value("${GOOGLE_APPLICATION_CREDENTIALS_JSON}")
    private String googleCredentialsJson;

    @PostConstruct
    public void init() {
        try {
            if (googleCredentialsJson == null || googleCredentialsJson.isEmpty()) {
                throw new IllegalArgumentException("GOOGLE_APPLICATION_CREDENTIALS_JSON is not set or empty");
            }
            GoogleCredentials credentials = GoogleCredentials.fromStream(new ByteArrayInputStream(googleCredentialsJson.getBytes()));

            FirebaseOptions options = new FirebaseOptions.Builder()
                    .setCredentials(credentials)
                    .setDatabaseUrl("https://\n" +
                            "planu-8cdd2.firebaseio.com/")
                    .setStorageBucket(bucket)
                    .build();
            FirebaseApp.initializeApp(options);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Bean
    public Bucket bucket() {
        return StorageClient.getInstance().bucket();
    }
}

