package com.moneyfarm.sections.investiblecash.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.ds.components.models.NotificationType;
import com.moneyfarm.sections.dashboard.shared.models.UiModelLinkSimpleCta;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: NotificationUiModel.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\nHÆ\u0003J?\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006#"}, d2 = {"Lcom/moneyfarm/sections/investiblecash/models/NotificationUiModel;", "Lcom/moneyfarm/sections/investiblecash/models/AbsInvestibleCashUiModel;", "type", "Lcom/moneyfarm/ds/components/models/NotificationType;", "title", "", "text", "customUniconsIcon", "Lcom/moneyfarm/ds/IconInterface;", "cta", "Lcom/moneyfarm/sections/dashboard/shared/models/UiModelLinkSimpleCta;", "<init>", "(Lcom/moneyfarm/ds/components/models/NotificationType;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/ds/IconInterface;Lcom/moneyfarm/sections/dashboard/shared/models/UiModelLinkSimpleCta;)V", "getType", "()Lcom/moneyfarm/ds/components/models/NotificationType;", "getTitle", "()Ljava/lang/String;", "getText", "getCustomUniconsIcon", "()Lcom/moneyfarm/ds/IconInterface;", "getCta", "()Lcom/moneyfarm/sections/dashboard/shared/models/UiModelLinkSimpleCta;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class NotificationUiModel extends AbsInvestibleCashUiModel {
    public static final int $stable = 8;
    private final UiModelLinkSimpleCta cta;
    private final IconInterface customUniconsIcon;
    private final String text;
    private final String title;
    private final NotificationType type;

    public static /* synthetic */ NotificationUiModel copy$default(NotificationUiModel notificationUiModel, NotificationType notificationType, String str, String str2, IconInterface iconInterface, UiModelLinkSimpleCta uiModelLinkSimpleCta, int i, Object obj) {
        if ((i & 1) != 0) {
            notificationType = notificationUiModel.type;
        }
        if ((i & 2) != 0) {
            str = notificationUiModel.title;
        }
        if ((i & 4) != 0) {
            str2 = notificationUiModel.text;
        }
        if ((i & 8) != 0) {
            iconInterface = notificationUiModel.customUniconsIcon;
        }
        if ((i & 16) != 0) {
            uiModelLinkSimpleCta = notificationUiModel.cta;
        }
        UiModelLinkSimpleCta uiModelLinkSimpleCta2 = uiModelLinkSimpleCta;
        String str3 = str2;
        return notificationUiModel.copy(notificationType, str, str3, iconInterface, uiModelLinkSimpleCta2);
    }

    /* renamed from: component1, reason: from getter */
    public final NotificationType getType() {
        return this.type;
    }

    /* renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component3, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* renamed from: component4, reason: from getter */
    public final IconInterface getCustomUniconsIcon() {
        return this.customUniconsIcon;
    }

    /* renamed from: component5, reason: from getter */
    public final UiModelLinkSimpleCta getCta() {
        return this.cta;
    }

    public final NotificationUiModel copy(NotificationType type, String title, String text, IconInterface customUniconsIcon, UiModelLinkSimpleCta cta) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(text, "text");
        return new NotificationUiModel(type, title, text, customUniconsIcon, cta);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NotificationUiModel)) {
            return false;
        }
        NotificationUiModel notificationUiModel = (NotificationUiModel) other;
        return Intrinsics.areEqual(this.type, notificationUiModel.type) && Intrinsics.areEqual(this.title, notificationUiModel.title) && Intrinsics.areEqual(this.text, notificationUiModel.text) && Intrinsics.areEqual(this.customUniconsIcon, notificationUiModel.customUniconsIcon) && Intrinsics.areEqual(this.cta, notificationUiModel.cta);
    }

    public int hashCode() {
        int hashCode = ((((this.type.hashCode() * 31) + this.title.hashCode()) * 31) + this.text.hashCode()) * 31;
        IconInterface iconInterface = this.customUniconsIcon;
        int hashCode2 = (hashCode + (iconInterface == null ? 0 : iconInterface.hashCode())) * 31;
        UiModelLinkSimpleCta uiModelLinkSimpleCta = this.cta;
        return hashCode2 + (uiModelLinkSimpleCta != null ? uiModelLinkSimpleCta.hashCode() : 0);
    }

    public String toString() {
        return "NotificationUiModel(type=" + this.type + ", title=" + this.title + ", text=" + this.text + ", customUniconsIcon=" + this.customUniconsIcon + ", cta=" + this.cta + ")";
    }

    public /* synthetic */ NotificationUiModel(NotificationType notificationType, String str, String str2, IconInterface iconInterface, UiModelLinkSimpleCta uiModelLinkSimpleCta, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(notificationType, str, str2, (i & 8) != 0 ? null : iconInterface, (i & 16) != 0 ? null : uiModelLinkSimpleCta);
    }

    public final UiModelLinkSimpleCta getCta() {
        return this.cta;
    }

    public final IconInterface getCustomUniconsIcon() {
        return this.customUniconsIcon;
    }

    public final String getText() {
        return this.text;
    }

    public final String getTitle() {
        return this.title;
    }

    public final NotificationType getType() {
        return this.type;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationUiModel(NotificationType type, String title, String text, IconInterface iconInterface, UiModelLinkSimpleCta uiModelLinkSimpleCta) {
        super(ViewHolderState.READY, null, 2, null);
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(text, "text");
        this.type = type;
        this.title = title;
        this.text = text;
        this.customUniconsIcon = iconInterface;
        this.cta = uiModelLinkSimpleCta;
    }
}
