package com.moneyfarm.ui.common;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.moneyfarm.R;
import com.moneyfarm.ds.components.NotificationView;
import com.moneyfarm.ds.components.models.NotificationType;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import defpackage.TYPE_HEADER;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ViewHolderNotification.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0017B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005JN\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000eH\u0002J2\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u000e¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/ui/common/ViewHolderNotification;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "setup", "", "text", "", "footer", "type", "Lcom/moneyfarm/ds/components/models/NotificationType;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Landroid/view/View$OnClickListener;", "cta", "ctaListener", "setItem", "item", "Lcom/moneyfarm/ui/common/ViewHolderNotification$Notification;", "customTitle", "customText", "customClickListener", "Notification", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ViewHolderNotification extends RecyclerView.ViewHolder {
    public static final int $stable = 8;

    /* compiled from: ViewHolderNotification.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Notification.values().length];
            try {
                iArr[Notification.AccountWaitingActivation.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Notification.PortfoliosFetchError.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Notification.Custom.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewHolderNotification(Context context) {
        super(new NotificationView(context, null, 0, 6, null));
        Intrinsics.checkNotNullParameter(context, "context");
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        TYPE_HEADER.setRecyclerViewLayoutParams(itemView);
        int dimensionPixelSize = this.itemView.getResources().getDimensionPixelSize(R.dimen.CommonMargin4);
        int dimensionPixelSize2 = this.itemView.getResources().getDimensionPixelSize(R.dimen.CommonMargin16);
        ViewGroup.LayoutParams layoutParams = this.itemView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = dimensionPixelSize;
        ViewGroup.LayoutParams layoutParams2 = this.itemView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = dimensionPixelSize;
        ViewGroup.LayoutParams layoutParams3 = this.itemView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams3).leftMargin = dimensionPixelSize2;
        ViewGroup.LayoutParams layoutParams4 = this.itemView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams4, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams4).rightMargin = dimensionPixelSize2;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: ViewHolderNotification.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/ui/common/ViewHolderNotification$Notification;", "", "<init>", "(Ljava/lang/String;I)V", "AccountWaitingActivation", "PortfoliosFetchError", TypedValues.Custom.NAME, "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class Notification {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Notification[] $VALUES;
        public static final Notification AccountWaitingActivation = new Notification("AccountWaitingActivation", 0);
        public static final Notification PortfoliosFetchError = new Notification("PortfoliosFetchError", 1);
        public static final Notification Custom = new Notification(TypedValues.Custom.NAME, 2);

        private static final /* synthetic */ Notification[] $values() {
            return new Notification[]{AccountWaitingActivation, PortfoliosFetchError, Custom};
        }

        public static EnumEntries<Notification> getEntries() {
            return $ENTRIES;
        }

        public static Notification valueOf(String str) {
            return (Notification) Enum.valueOf(Notification.class, str);
        }

        public static Notification[] values() {
            return (Notification[]) $VALUES.clone();
        }

        private Notification(String str, int i) {
        }

        static {
            Notification[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    static /* synthetic */ void setup$default(ViewHolderNotification viewHolderNotification, CharSequence charSequence, CharSequence charSequence2, NotificationType notificationType, View.OnClickListener onClickListener, CharSequence charSequence3, View.OnClickListener onClickListener2, int i, Object obj) {
        if ((i & 1) != 0) {
            charSequence = null;
        }
        if ((i & 2) != 0) {
            charSequence2 = null;
        }
        if ((i & 4) != 0) {
            notificationType = NotificationType.Info.INSTANCE;
        }
        if ((i & 8) != 0) {
            onClickListener = null;
        }
        if ((i & 16) != 0) {
            charSequence3 = null;
        }
        if ((i & 32) != 0) {
            onClickListener2 = null;
        }
        viewHolderNotification.setup(charSequence, charSequence2, notificationType, onClickListener, charSequence3, onClickListener2);
    }

    private final void setup(CharSequence text, CharSequence footer, NotificationType type, View.OnClickListener listener, CharSequence cta, View.OnClickListener ctaListener) {
        View view = this.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.moneyfarm.ds.components.NotificationView");
        NotificationView notificationView = (NotificationView) view;
        notificationView.setTitle(text);
        notificationView.setText(footer);
        NotificationView.setStyle$default(notificationView, type, false, false, 6, null);
        notificationView.setOnClickListener(listener);
        notificationView.setClickable(listener != null);
        notificationView.setCTA(cta, ctaListener);
    }

    public static /* synthetic */ void setItem$default(ViewHolderNotification viewHolderNotification, Notification notification, CharSequence charSequence, CharSequence charSequence2, View.OnClickListener onClickListener, int i, Object obj) {
        if ((i & 2) != 0) {
            charSequence = null;
        }
        if ((i & 4) != 0) {
            charSequence2 = null;
        }
        if ((i & 8) != 0) {
            onClickListener = null;
        }
        viewHolderNotification.setItem(notification, charSequence, charSequence2, onClickListener);
    }

    public final void setItem(Notification item, CharSequence customTitle, CharSequence customText, View.OnClickListener customClickListener) {
        Intrinsics.checkNotNullParameter(item, "item");
        int i = WhenMappings.$EnumSwitchMapping$0[item.ordinal()];
        if (i == 1) {
            setup$default(this, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13372getDashboardNotificationActivatingAccountTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13371getDashboardNotificationActivatingAccountSubtitleJxLJQgU(), new MfSParam[0]), null, null, null, null, 60, null);
        } else if (i == 2) {
            setup$default(this, null, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13410getDashboardPortfoliosLoadingErrorJxLJQgU(), new MfSParam[0]), NotificationType.Error.INSTANCE, null, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13911getGenericCtaRetryJxLJQgU(), new MfSParam[0]), customClickListener, 9, null);
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            setup$default(this, customTitle, customText, null, customClickListener, null, null, 52, null);
        }
    }
}
