package com.moneyfarm.ui.models;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.ds.components.NotificationView;
import com.moneyfarm.ds.components.models.NotificationType;
import io.sentry.protocol.Device;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: NotificationUiModel.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 ,2\u00020\u0001:\u0001,Bc\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0017\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000bHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u000fHÆ\u0003Jg\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÆ\u0001J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020*HÖ\u0001J\t\u0010+\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u001f\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006-"}, d2 = {"Lcom/moneyfarm/ui/models/NotificationUiModel;", "", "type", "Lcom/moneyfarm/ds/components/models/NotificationType;", "title", "", "text", "customUniconsIcon", "Lcom/moneyfarm/ds/IconInterface;", "ctaLabel", "ctaListener", "Lkotlin/Function1;", "Landroid/view/View;", "", "cardListener", "Landroid/view/View$OnClickListener;", "<init>", "(Lcom/moneyfarm/ds/components/models/NotificationType;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/ds/IconInterface;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroid/view/View$OnClickListener;)V", "getType", "()Lcom/moneyfarm/ds/components/models/NotificationType;", "getTitle", "()Ljava/lang/String;", "getText", "getCustomUniconsIcon", "()Lcom/moneyfarm/ds/IconInterface;", "getCtaLabel", "getCtaListener", "()Lkotlin/jvm/functions/Function1;", "getCardListener", "()Landroid/view/View$OnClickListener;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final /* data */ class NotificationUiModel {
    private final View.OnClickListener cardListener;
    private final String ctaLabel;
    private final Function1<View, Unit> ctaListener;
    private final IconInterface customUniconsIcon;
    private final String text;
    private final String title;
    private final NotificationType type;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public static /* synthetic */ NotificationUiModel copy$default(NotificationUiModel notificationUiModel, NotificationType notificationType, String str, String str2, IconInterface iconInterface, String str3, Function1 function1, View.OnClickListener onClickListener, int i, Object obj) {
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
            str3 = notificationUiModel.ctaLabel;
        }
        if ((i & 32) != 0) {
            function1 = notificationUiModel.ctaListener;
        }
        if ((i & 64) != 0) {
            onClickListener = notificationUiModel.cardListener;
        }
        Function1 function12 = function1;
        View.OnClickListener onClickListener2 = onClickListener;
        String str4 = str3;
        String str5 = str2;
        return notificationUiModel.copy(notificationType, str, str5, iconInterface, str4, function12, onClickListener2);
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
    public final String getCtaLabel() {
        return this.ctaLabel;
    }

    public final Function1<View, Unit> component6() {
        return this.ctaListener;
    }

    /* renamed from: component7, reason: from getter */
    public final View.OnClickListener getCardListener() {
        return this.cardListener;
    }

    public final NotificationUiModel copy(NotificationType type, String title, String text, IconInterface customUniconsIcon, String ctaLabel, Function1<? super View, Unit> ctaListener, View.OnClickListener cardListener) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new NotificationUiModel(type, title, text, customUniconsIcon, ctaLabel, ctaListener, cardListener);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NotificationUiModel)) {
            return false;
        }
        NotificationUiModel notificationUiModel = (NotificationUiModel) other;
        return Intrinsics.areEqual(this.type, notificationUiModel.type) && Intrinsics.areEqual(this.title, notificationUiModel.title) && Intrinsics.areEqual(this.text, notificationUiModel.text) && Intrinsics.areEqual(this.customUniconsIcon, notificationUiModel.customUniconsIcon) && Intrinsics.areEqual(this.ctaLabel, notificationUiModel.ctaLabel) && Intrinsics.areEqual(this.ctaListener, notificationUiModel.ctaListener) && Intrinsics.areEqual(this.cardListener, notificationUiModel.cardListener);
    }

    public int hashCode() {
        int hashCode = this.type.hashCode() * 31;
        String str = this.title;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.text;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        IconInterface iconInterface = this.customUniconsIcon;
        int hashCode4 = (hashCode3 + (iconInterface == null ? 0 : iconInterface.hashCode())) * 31;
        String str3 = this.ctaLabel;
        int hashCode5 = (hashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Function1<View, Unit> function1 = this.ctaListener;
        int hashCode6 = (hashCode5 + (function1 == null ? 0 : function1.hashCode())) * 31;
        View.OnClickListener onClickListener = this.cardListener;
        return hashCode6 + (onClickListener != null ? onClickListener.hashCode() : 0);
    }

    public String toString() {
        return "NotificationUiModel(type=" + this.type + ", title=" + this.title + ", text=" + this.text + ", customUniconsIcon=" + this.customUniconsIcon + ", ctaLabel=" + this.ctaLabel + ", ctaListener=" + this.ctaListener + ", cardListener=" + this.cardListener + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public NotificationUiModel(NotificationType type, String str, String str2, IconInterface iconInterface, String str3, Function1<? super View, Unit> function1, View.OnClickListener onClickListener) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
        this.title = str;
        this.text = str2;
        this.customUniconsIcon = iconInterface;
        this.ctaLabel = str3;
        this.ctaListener = function1;
        this.cardListener = onClickListener;
    }

    public /* synthetic */ NotificationUiModel(NotificationType notificationType, String str, String str2, IconInterface iconInterface, String str3, Function1 function1, View.OnClickListener onClickListener, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(notificationType, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : iconInterface, (i & 16) != 0 ? null : str3, (i & 32) != 0 ? null : function1, (i & 64) != 0 ? null : onClickListener);
    }

    public final NotificationType getType() {
        return this.type;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getText() {
        return this.text;
    }

    public final IconInterface getCustomUniconsIcon() {
        return this.customUniconsIcon;
    }

    public final String getCtaLabel() {
        return this.ctaLabel;
    }

    public final Function1<View, Unit> getCtaListener() {
        return this.ctaListener;
    }

    public final View.OnClickListener getCardListener() {
        return this.cardListener;
    }

    /* compiled from: NotificationUiModel.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u0005*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b¨\u0006\t"}, d2 = {"Lcom/moneyfarm/ui/models/NotificationUiModel$Companion;", "", "<init>", "()V", "applyUiModel", "", "Lcom/moneyfarm/ds/components/NotificationView;", Device.JsonKeys.MODEL, "Lcom/moneyfarm/ui/models/NotificationUiModel;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void applyUiModel(NotificationView notificationView, NotificationUiModel model) {
            Intrinsics.checkNotNullParameter(notificationView, "<this>");
            Intrinsics.checkNotNullParameter(model, "model");
            NotificationView.setStyle$default(notificationView, model.getType(), false, false, 6, null);
            notificationView.setTitle(model.getTitle());
            notificationView.setText(model.getText());
            IconInterface customUniconsIcon = model.getCustomUniconsIcon();
            if (customUniconsIcon != null) {
                notificationView.setCustomIcon(customUniconsIcon);
            }
            String ctaLabel = model.getCtaLabel();
            final Function1<View, Unit> ctaListener = model.getCtaListener();
            notificationView.setCTA(ctaLabel, ctaListener != null ? new View.OnClickListener() { // from class: com.moneyfarm.ui.models.NotificationUiModel$Companion$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    Function1.this.invoke(view);
                }
            } : null);
            notificationView.setFullCardClick(model.getCardListener());
        }
    }
}
