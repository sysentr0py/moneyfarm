package com.moneyfarm.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.utils.CustomizationUtils;
import com.moneyfarm.databinding.UiComponentFadingToolbarBinding;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.IconInterface;
import defpackage.isNotAttached;
import io.sentry.Session;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FadingToolbar.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0014B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\u0011J\u000e\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0007R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/ui/FadingToolbar;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/moneyfarm/databinding/UiComponentFadingToolbarBinding;", "setupComponent", "", "toolbarIcon", "Lcom/moneyfarm/ui/FadingToolbar$ToolbarIcon;", "toolbarHeight", "(Lcom/moneyfarm/ui/FadingToolbar$ToolbarIcon;Ljava/lang/Integer;)V", "setVerticalScroll", "scrollY", "ToolbarIcon", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class FadingToolbar extends FrameLayout {
    public static final int $stable = 8;
    private final UiComponentFadingToolbarBinding binding;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FadingToolbar(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FadingToolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FadingToolbar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        UiComponentFadingToolbarBinding inflate = UiComponentFadingToolbarBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        CustomizationUtils.INSTANCE.setAlphaSelector(inflate.ctaIcon);
    }

    public /* synthetic */ FadingToolbar(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* compiled from: FadingToolbar.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/ui/FadingToolbar$ToolbarIcon;", "", "icon", "Lcom/moneyfarm/ds/IconInterface;", "onClickListener", "Landroid/view/View$OnClickListener;", "<init>", "(Lcom/moneyfarm/ds/IconInterface;Landroid/view/View$OnClickListener;)V", "getIcon", "()Lcom/moneyfarm/ds/IconInterface;", "getOnClickListener", "()Landroid/view/View$OnClickListener;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* data */ class ToolbarIcon {
        public static final int $stable = 8;
        private final IconInterface icon;
        private final View.OnClickListener onClickListener;

        public static /* synthetic */ ToolbarIcon copy$default(ToolbarIcon toolbarIcon, IconInterface iconInterface, View.OnClickListener onClickListener, int i, Object obj) {
            if ((i & 1) != 0) {
                iconInterface = toolbarIcon.icon;
            }
            if ((i & 2) != 0) {
                onClickListener = toolbarIcon.onClickListener;
            }
            return toolbarIcon.copy(iconInterface, onClickListener);
        }

        /* renamed from: component1, reason: from getter */
        public final IconInterface getIcon() {
            return this.icon;
        }

        /* renamed from: component2, reason: from getter */
        public final View.OnClickListener getOnClickListener() {
            return this.onClickListener;
        }

        public final ToolbarIcon copy(IconInterface icon, View.OnClickListener onClickListener) {
            Intrinsics.checkNotNullParameter(icon, "icon");
            Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
            return new ToolbarIcon(icon, onClickListener);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ToolbarIcon)) {
                return false;
            }
            ToolbarIcon toolbarIcon = (ToolbarIcon) other;
            return Intrinsics.areEqual(this.icon, toolbarIcon.icon) && Intrinsics.areEqual(this.onClickListener, toolbarIcon.onClickListener);
        }

        public int hashCode() {
            return (this.icon.hashCode() * 31) + this.onClickListener.hashCode();
        }

        public String toString() {
            return "ToolbarIcon(icon=" + this.icon + ", onClickListener=" + this.onClickListener + ")";
        }

        public ToolbarIcon(IconInterface icon, View.OnClickListener onClickListener) {
            Intrinsics.checkNotNullParameter(icon, "icon");
            Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
            this.icon = icon;
            this.onClickListener = onClickListener;
        }

        public final IconInterface getIcon() {
            return this.icon;
        }

        public final View.OnClickListener getOnClickListener() {
            return this.onClickListener;
        }
    }

    public static /* synthetic */ void setupComponent$default(FadingToolbar fadingToolbar, ToolbarIcon toolbarIcon, Integer num, int i, Object obj) {
        if ((i & 2) != 0) {
            num = null;
        }
        fadingToolbar.setupComponent(toolbarIcon, num);
    }

    public final void setupComponent(ToolbarIcon toolbarIcon, Integer toolbarHeight) {
        Intrinsics.checkNotNullParameter(toolbarIcon, "toolbarIcon");
        if (toolbarHeight != null) {
            toolbarHeight.intValue();
            ConstraintLayout root = this.binding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            ConstraintLayout constraintLayout = root;
            ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
            if (layoutParams != null) {
                int intValue = toolbarHeight.intValue();
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                layoutParams.height = (int) isNotAttached.dpToPx(intValue, context);
                constraintLayout.setLayoutParams(layoutParams);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
        }
        ImageView imageView = this.binding.ctaIcon;
        IconInterface icon = toolbarIcon.getIcon();
        Context context2 = imageView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        imageView.setImageDrawable(icon.drawable(context2, 24, 6, R.color.AccentBasePrimaryRegular));
        imageView.setOnClickListener(toolbarIcon.getOnClickListener());
    }

    public final void setVerticalScroll(int scrollY) {
        this.binding.imageViewBackground.setAlpha(Float.min(1.0f, scrollY / 56.0f));
    }
}
