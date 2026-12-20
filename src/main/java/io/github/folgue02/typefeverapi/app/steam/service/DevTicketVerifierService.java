package io.github.folgue02.typefeverapi.app.steam.service;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("dev")
public class DevTicketVerifierService implements ITicketVerifierService{
	@Override
	public long verifyTicket(String ticket) {
		// In dev mode, the "ticket" from the client, is the actual steam id of the user.
		return Long.valueOf(ticket);
	}
}
