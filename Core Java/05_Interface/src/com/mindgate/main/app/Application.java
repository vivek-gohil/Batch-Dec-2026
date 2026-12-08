package com.mindgate.main.app;

import com.mindgate.main.domain.Share;

public class Application {
	private Share share;

	public Application(Share share) {
		this.share = share;
	}

	public void shareToApplication(String location) {
		share.shareItem(location);
	}
}
