package murphy.springframework.spring6webclient.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.reactive.function.client.WebClientCustomizer;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.oauth2.client.ReactiveOAuth2AuthorizedClientManager;
import org.springframework.security.oauth2.client.web.reactive.function.client.ServerOAuth2AuthorizedClientExchangeFilterFunction;
import org.springframework.web.reactive.function.client.WebClient;

import org.zalando.logbook.Logbook;
import org.zalando.logbook.spring.webflux.LogbookExchangeFilterFunction;

@Configuration
public class WebClientConfig implements WebClientCustomizer {

	private final String rootUrl;
	private final ReactiveOAuth2AuthorizedClientManager auth2AuthorizedClientManager;

	public WebClientConfig(@Value("${webclient.rooturl}") String rootUrl,
			ReactiveOAuth2AuthorizedClientManager auth2AuthorizedClientManager) {
		this.rootUrl = rootUrl;
		this.auth2AuthorizedClientManager = auth2AuthorizedClientManager;
	}

	@Override
	public void customize(WebClient.Builder webClientBuilder) {
		ServerOAuth2AuthorizedClientExchangeFilterFunction oAuth
				 = new ServerOAuth2AuthorizedClientExchangeFilterFunction(auth2AuthorizedClientManager);
		oAuth.setDefaultClientRegistrationId("springauth");
		LogbookExchangeFilterFunction logbookExchangeFilterFunction = new LogbookExchangeFilterFunction(Logbook.builder().build());

		webClientBuilder.filter(oAuth).filter(logbookExchangeFilterFunction).baseUrl(rootUrl);
	}
}
