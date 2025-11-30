package com.moneyfarm.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.R;
import com.moneyfarm.ds.components.NotificationView;
import com.moneyfarm.ds.components.models.NotificationType;
import defpackage.isNotAttached;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CellNotification.kt */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\b\u0010\u000e\u001a\u00020\u000fH\u0014J;\u0010\u0010\u001a\u00020\u000f2\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\n2\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\n2\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\n2\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u0019\u001a\u00020\rH\u0016J\u0010\u0010\u001a\u001a\u00020\u000f2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cJ\u0010\u0010\u001d\u001a\u00020\u000f2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cJ\u001e\u0010\u001e\u001a\u00020\u000f2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010!J\u000e\u0010\"\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020$R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/moneyfarm/ui/CellNotification;", "Lcom/moneyfarm/ui/CellSelection;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "mContent", "Lcom/moneyfarm/ds/components/NotificationView;", "onViewInflated", "", "setupMargins", "marginLeftRes", "marginTopRes", "marginRightRes", "marginBottomRes", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "setContent", "view", "Landroid/view/View;", "getContent", "setTitle", "txt", "", "setText", "setCTA", "cta", "ctaListener", "Landroid/view/View$OnClickListener;", "setStyle", "style", "Lcom/moneyfarm/ds/components/models/NotificationType;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class CellNotification extends CellSelection {
    public static final int $stable = 8;
    private NotificationView mContent;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CellNotification(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CellNotification(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CellNotification(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.moneyfarm.ui.CellSelection
    protected void onViewInflated() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        setContent(new NotificationView(context, null, 0, 6, null));
    }

    public static /* synthetic */ void setupMargins$default(CellNotification cellNotification, Integer num, Integer num2, Integer num3, Integer num4, int i, Object obj) {
        if ((i & 1) != 0) {
            num = null;
        }
        if ((i & 2) != 0) {
            num2 = null;
        }
        if ((i & 4) != 0) {
            num3 = null;
        }
        if ((i & 8) != 0) {
            num4 = null;
        }
        cellNotification.setupMargins(num, num2, num3, num4);
    }

    public final void setupMargins(Integer marginLeftRes, Integer marginTopRes, Integer marginRightRes, Integer marginBottomRes) {
        NotificationView notificationView = this.mContent;
        if (notificationView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            notificationView = null;
        }
        isNotAttached.setupMargins(notificationView, marginLeftRes, marginTopRes, marginRightRes, marginBottomRes);
    }

    @Override // com.moneyfarm.ui.CellSelection
    public void setContent(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        NotificationView notificationView = null;
        NotificationView notificationView2 = view instanceof NotificationView ? (NotificationView) view : null;
        if (notificationView2 == null) {
            throw new IllegalArgumentException("Argument view: View must be a NotificationView");
        }
        this.mContent = notificationView2;
        if (notificationView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            notificationView2 = null;
        }
        notificationView2.setId(R.id.selection_alert_view);
        NotificationView notificationView3 = this.mContent;
        if (notificationView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
        } else {
            notificationView = notificationView3;
        }
        super.setContent(notificationView);
    }

    @Override // com.moneyfarm.ui.CellSelection
    public NotificationView getContent() {
        NotificationView notificationView = this.mContent;
        if (notificationView != null) {
            return notificationView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mContent");
        return null;
    }

    public final void setTitle(CharSequence txt) {
        NotificationView notificationView = this.mContent;
        if (notificationView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            notificationView = null;
        }
        notificationView.setTitle(txt);
    }

    public final void setText(CharSequence txt) {
        NotificationView notificationView = this.mContent;
        if (notificationView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            notificationView = null;
        }
        notificationView.setText(txt);
    }

    public static /* synthetic */ void setCTA$default(CellNotification cellNotification, CharSequence charSequence, View.OnClickListener onClickListener, int i, Object obj) {
        if ((i & 1) != 0) {
            charSequence = null;
        }
        if ((i & 2) != 0) {
            onClickListener = null;
        }
        cellNotification.setCTA(charSequence, onClickListener);
    }

    public final void setCTA(CharSequence cta, View.OnClickListener ctaListener) {
        NotificationView notificationView = this.mContent;
        if (notificationView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            notificationView = null;
        }
        notificationView.setCTA(cta, ctaListener);
    }

    public final void setStyle(NotificationType style) {
        Intrinsics.checkNotNullParameter(style, "style");
        NotificationView notificationView = this.mContent;
        if (notificationView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            notificationView = null;
        }
        NotificationView.setStyle$default(notificationView, style, false, false, 6, null);
    }
}
