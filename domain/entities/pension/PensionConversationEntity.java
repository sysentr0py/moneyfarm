package com.moneyfarm.domain.entities.pension;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PensionConversationEntity.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/moneyfarm/domain/entities/pension/PensionConversationEntity;", "", "id", "", "subject", "unreadMessages", "", "updatedAt", "Ljava/util/Date;", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/util/Date;)V", "getId", "()Ljava/lang/String;", "getSubject", "getUnreadMessages", "()I", "getUpdatedAt", "()Ljava/util/Date;", "component1", "component2", "component3", "component4", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class PensionConversationEntity {
    private final String id;
    private final String subject;
    private final int unreadMessages;
    private final Date updatedAt;

    public static /* synthetic */ PensionConversationEntity copy$default(PensionConversationEntity pensionConversationEntity, String str, String str2, int i, Date date, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = pensionConversationEntity.id;
        }
        if ((i2 & 2) != 0) {
            str2 = pensionConversationEntity.subject;
        }
        if ((i2 & 4) != 0) {
            i = pensionConversationEntity.unreadMessages;
        }
        if ((i2 & 8) != 0) {
            date = pensionConversationEntity.updatedAt;
        }
        return pensionConversationEntity.copy(str, str2, i, date);
    }

    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final String getSubject() {
        return this.subject;
    }

    /* renamed from: component3, reason: from getter */
    public final int getUnreadMessages() {
        return this.unreadMessages;
    }

    /* renamed from: component4, reason: from getter */
    public final Date getUpdatedAt() {
        return this.updatedAt;
    }

    public final PensionConversationEntity copy(String id, String subject, int unreadMessages, Date updatedAt) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(subject, "subject");
        Intrinsics.checkNotNullParameter(updatedAt, "updatedAt");
        return new PensionConversationEntity(id, subject, unreadMessages, updatedAt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PensionConversationEntity)) {
            return false;
        }
        PensionConversationEntity pensionConversationEntity = (PensionConversationEntity) other;
        return Intrinsics.areEqual(this.id, pensionConversationEntity.id) && Intrinsics.areEqual(this.subject, pensionConversationEntity.subject) && this.unreadMessages == pensionConversationEntity.unreadMessages && Intrinsics.areEqual(this.updatedAt, pensionConversationEntity.updatedAt);
    }

    public int hashCode() {
        return (((((this.id.hashCode() * 31) + this.subject.hashCode()) * 31) + Integer.hashCode(this.unreadMessages)) * 31) + this.updatedAt.hashCode();
    }

    public String toString() {
        return "PensionConversationEntity(id=" + this.id + ", subject=" + this.subject + ", unreadMessages=" + this.unreadMessages + ", updatedAt=" + this.updatedAt + ")";
    }

    public PensionConversationEntity(String id, String subject, int i, Date updatedAt) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(subject, "subject");
        Intrinsics.checkNotNullParameter(updatedAt, "updatedAt");
        this.id = id;
        this.subject = subject;
        this.unreadMessages = i;
        this.updatedAt = updatedAt;
    }

    public final String getId() {
        return this.id;
    }

    public final String getSubject() {
        return this.subject;
    }

    public final int getUnreadMessages() {
        return this.unreadMessages;
    }

    public final Date getUpdatedAt() {
        return this.updatedAt;
    }
}
