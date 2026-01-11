package com.server.EmbeddedServers;

import java.util.List;
import java.util.Map;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@ConfigurationProperties(prefix = "app")
//@Component
public class AppConfig {

	private String name;
	private int timeout;
	private Features features;
	private List<String> servers;
	private Map<String, String> endpoints;

	public static class Features {
		private boolean beta;
		private boolean newUi;

		public boolean isBeta() {
			return beta;
		}

		public void setBeta(boolean beta) {
			this.beta = beta;
		}

		public boolean isNewUi() {
			return newUi;
		}

		public void setNewUi(boolean newUi) {
			this.newUi = newUi;
		}

	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getTimeout() {
		return timeout;
	}

	public void setTimeout(int timeout) {
		this.timeout = timeout;
	}

	public Features getFeatures() {
		return features;
	}

	public void setFeatures(Features features) {
		this.features = features;
	}

	public List<String> getServers() {
		return servers;
	}

	public void setServers(List<String> servers) {
		this.servers = servers;
	}

	public Map<String, String> getEndpoints() {
		return endpoints;
	}

	public void setEndpoints(Map<String, String> endpoints) {
		this.endpoints = endpoints;
	}

}
