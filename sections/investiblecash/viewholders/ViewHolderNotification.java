package com.moneyfarm.sections.investiblecash.viewholders;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.moneyfarm.databinding.EntryInvestibleCashNotificationBinding;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.ds.components.NotificationView;
import com.moneyfarm.sections.dashboard.shared.models.UiModelLinkSimpleCta;
import com.moneyfarm.sections.investiblecash.models.NotificationUiModel;
import io.sentry.protocol.Device;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ViewHolderNotification.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/sections/investiblecash/viewholders/ViewHolderNotification;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/moneyfarm/databinding/EntryInvestibleCashNotificationBinding;", "<init>", "(Lcom/moneyfarm/databinding/EntryInvestibleCashNotificationBinding;)V", "bind", "", Device.JsonKeys.MODEL, "Lcom/moneyfarm/sections/investiblecash/models/NotificationUiModel;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ViewHolderNotification extends RecyclerView.ViewHolder {
    private final EntryInvestibleCashNotificationBinding binding;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public /* synthetic */ ViewHolderNotification(EntryInvestibleCashNotificationBinding entryInvestibleCashNotificationBinding, DefaultConstructorMarker defaultConstructorMarker) {
        this(entryInvestibleCashNotificationBinding);
    }

    private ViewHolderNotification(EntryInvestibleCashNotificationBinding entryInvestibleCashNotificationBinding) {
        super(entryInvestibleCashNotificationBinding.getRoot());
        this.binding = entryInvestibleCashNotificationBinding;
    }

    /* compiled from: ViewHolderNotification.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/investiblecash/viewholders/ViewHolderNotification$Companion;", "", "<init>", "()V", "get", "Lcom/moneyfarm/sections/investiblecash/viewholders/ViewHolderNotification;", "parent", "Landroid/view/ViewGroup;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ViewHolderNotification get(ViewGroup parent) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            EntryInvestibleCashNotificationBinding inflate = EntryInvestibleCashNotificationBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            return new ViewHolderNotification(inflate, null);
        }
    }

    public final void bind(NotificationUiModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        NotificationView notificationView = this.binding.notification;
        NotificationView.setStyle$default(notificationView, model.getType(), false, false, 6, null);
        notificationView.setTitle(model.getTitle());
        notificationView.setText(model.getText());
        IconInterface customUniconsIcon = model.getCustomUniconsIcon();
        if (customUniconsIcon != null) {
            notificationView.setCustomIcon(customUniconsIcon);
        }
        UiModelLinkSimpleCta cta = model.getCta();
        String label = cta != null ? cta.getLabel() : null;
        UiModelLinkSimpleCta cta2 = model.getCta();
        notificationView.setCTA(label, cta2 != null ? cta2.getListener() : null);
    }
}
