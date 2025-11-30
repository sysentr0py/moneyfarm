package com.moneyfarm.domain.entities.pension;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PensionConversationMessageEntity.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/moneyfarm/domain/entities/pension/PensionConversationMessageEntity;", "", "id", "", "content", "sender", "createdAt", "Ljava/util/Date;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;)V", "getId", "()Ljava/lang/String;", "getContent", "getSender", "getCreatedAt", "()Ljava/util/Date;", "component1", "component2", "component3", "component4", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "Companion", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class PensionConversationMessageEntity {
    public static final String SENDER_CUSTOMER = "customer";
    public static final String SENDER_SYSTEM = "system";
    private final String content;
    private final Date createdAt;
    private final String id;
    private final String sender;

    public static /* synthetic */ PensionConversationMessageEntity copy$default(PensionConversationMessageEntity pensionConversationMessageEntity, String str, String str2, String str3, Date date, int i, Object obj) {
        if ((i & 1) != 0) {
            str = pensionConversationMessageEntity.id;
        }
        if ((i & 2) != 0) {
            str2 = pensionConversationMessageEntity.content;
        }
        if ((i & 4) != 0) {
            str3 = pensionConversationMessageEntity.sender;
        }
        if ((i & 8) != 0) {
            date = pensionConversationMessageEntity.createdAt;
        }
        return pensionConversationMessageEntity.copy(str, str2, str3, date);
    }

    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    /* renamed from: component3, reason: from getter */
    public final String getSender() {
        return this.sender;
    }

    /* renamed from: component4, reason: from getter */
    public final Date getCreatedAt() {
        return this.createdAt;
    }

    public final PensionConversationMessageEntity copy(String id, String content, String sender, Date createdAt) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(sender, "sender");
        Intrinsics.checkNotNullParameter(createdAt, "createdAt");
        return new PensionConversationMessageEntity(id, content, sender, createdAt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PensionConversationMessageEntity)) {
            return false;
        }
        PensionConversationMessageEntity pensionConversationMessageEntity = (PensionConversationMessageEntity) other;
        return Intrinsics.areEqual(this.id, pensionConversationMessageEntity.id) && Intrinsics.areEqual(this.content, pensionConversationMessageEntity.content) && Intrinsics.areEqual(this.sender, pensionConversationMessageEntity.sender) && Intrinsics.areEqual(this.createdAt, pensionConversationMessageEntity.createdAt);
    }

    public int hashCode() {
        return (((((this.id.hashCode() * 31) + this.content.hashCode()) * 31) + this.sender.hashCode()) * 31) + this.createdAt.hashCode();
    }

    public String toString() {
        return "PensionConversationMessageEntity(id=" + this.id + ", content=" + this.content + ", sender=" + this.sender + ", createdAt=" + this.createdAt + ")";
    }

    public PensionConversationMessageEntity(String id, String content, String sender, Date createdAt) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(sender, "sender");
        Intrinsics.checkNotNullParameter(createdAt, "createdAt");
        this.id = id;
        this.content = content;
        this.sender = sender;
        this.createdAt = createdAt;
    }

    public final String getContent() {
        return this.content;
    }

    public final Date getCreatedAt() {
        return this.createdAt;
    }

    public final String getId() {
        return this.id;
    }

    public final String getSender() {
        return this.sender;
    }
}
