package com.lacouf.rsbjwt.model.embeddable.notifications;

import com.lacouf.rsbjwt.model.ENUM.notifications.NotificationActionType;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import org.hibernate.annotations.Immutable;
import org.jspecify.annotations.NonNull;

@Embeddable
public class NotificationAction {
	protected NotificationAction() {}

	@Immutable
	@Enumerated(EnumType.STRING)
	@Column(name = "action_type", nullable = false)
	private NotificationActionType type;

	@Immutable
	@Column(name = "action_reference_id")
	private Long referenceId;

	public NotificationAction(@NonNull NotificationActionType type) {
		this(type, null);
	}

	public NotificationAction(@NonNull NotificationActionType type, Long referenceId) {
		this.type = type;
		this.referenceId = referenceId;
	}

	public NotificationActionType getType() {
		return type;
	}

	public Long getReferenceId() {
		return referenceId;
	}
}
