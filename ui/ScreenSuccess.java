package com.moneyfarm.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.moneyfarm.MfAbsFragment;
import com.moneyfarm.R;
import com.moneyfarm.databinding.UiComponentHeaderCommonTextBinding;
import com.moneyfarm.databinding.UiComponentHeaderIconBinding;
import com.moneyfarm.databinding.UiComponentScreenSuccessBinding;
import com.moneyfarm.ui.common.ContentCard;
import io.sentry.Session;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ScreenSuccess.kt */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 32\u00020\u0001:\u00013B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015J\n\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0002J\u000e\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u001aJ\b\u0010\u001b\u001a\u00020\u0013H\u0002J\u0010\u0010\u001c\u001a\u00020\u00132\b\b\u0001\u0010\u001d\u001a\u00020\nJ\u001a\u0010\u001e\u001a\u00020\u00132\b\u0010\u001f\u001a\u0004\u0018\u00010 2\b\b\u0002\u0010!\u001a\u00020\nJ\u001a\u0010\"\u001a\u00020\u00132\b\u0010\u001f\u001a\u0004\u0018\u00010 2\b\b\u0002\u0010!\u001a\u00020\nJ\u0018\u0010#\u001a\u00020\u00132\b\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u0010$\u001a\u00020%J\u0006\u0010&\u001a\u00020'J\u0010\u0010(\u001a\u00020\u00132\b\u0010)\u001a\u0004\u0018\u00010*J\u000e\u0010+\u001a\u00020\u00132\u0006\u0010)\u001a\u00020*J6\u0010,\u001a\u00020\u00132\u0006\u0010)\u001a\u00020*2\b\b\u0002\u0010-\u001a\u00020\n2\b\b\u0002\u0010.\u001a\u00020\n2\b\b\u0002\u0010/\u001a\u00020\n2\b\b\u0002\u00100\u001a\u00020\nJ\u0006\u00101\u001a\u000202R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00064"}, d2 = {"Lcom/moneyfarm/ui/ScreenSuccess;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/moneyfarm/databinding/UiComponentScreenSuccessBinding;", "bindingHeader", "Lcom/moneyfarm/databinding/UiComponentHeaderIconBinding;", "bindingHeaderText", "Lcom/moneyfarm/databinding/UiComponentHeaderCommonTextBinding;", "setupToolbar", "", Request.JsonKeys.FRAGMENT, "Landroidx/fragment/app/Fragment;", "getToolbar", "Landroidx/appcompat/widget/Toolbar;", "showToolbar", "show", "", "checkDividersVisibility", "setIcon", "resId", "setTitle", "txt", "", "textGravity", "setSubtitle", "setButton", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Landroid/view/View$OnClickListener;", "getButton", "Lcom/moneyfarm/ui/ButtonSimple;", "setContent", "child", "Landroid/view/View;", "addContent", "addContentToWrapperNoCard", "marginLeftRes", "marginTopRes", "marginRightRes", "marginBottomRes", "addCard", "Lcom/moneyfarm/ui/common/ContentCard;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ScreenSuccess extends FrameLayout {
    private final UiComponentScreenSuccessBinding binding;
    private final UiComponentHeaderIconBinding bindingHeader;
    private final UiComponentHeaderCommonTextBinding bindingHeaderText;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenSuccess(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        UiComponentScreenSuccessBinding inflate = UiComponentScreenSuccessBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        UiComponentHeaderIconBinding bind = UiComponentHeaderIconBinding.bind(inflate.getRoot());
        Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
        this.bindingHeader = bind;
        UiComponentHeaderCommonTextBinding bind2 = UiComponentHeaderCommonTextBinding.bind(bind.getRoot());
        Intrinsics.checkNotNullExpressionValue(bind2, "bind(...)");
        this.bindingHeaderText = bind2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenSuccess(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        UiComponentScreenSuccessBinding inflate = UiComponentScreenSuccessBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        UiComponentHeaderIconBinding bind = UiComponentHeaderIconBinding.bind(inflate.getRoot());
        Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
        this.bindingHeader = bind;
        UiComponentHeaderCommonTextBinding bind2 = UiComponentHeaderCommonTextBinding.bind(bind.getRoot());
        Intrinsics.checkNotNullExpressionValue(bind2, "bind(...)");
        this.bindingHeaderText = bind2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenSuccess(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        UiComponentScreenSuccessBinding inflate = UiComponentScreenSuccessBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        UiComponentHeaderIconBinding bind = UiComponentHeaderIconBinding.bind(inflate.getRoot());
        Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
        this.bindingHeader = bind;
        UiComponentHeaderCommonTextBinding bind2 = UiComponentHeaderCommonTextBinding.bind(bind.getRoot());
        Intrinsics.checkNotNullExpressionValue(bind2, "bind(...)");
        this.bindingHeaderText = bind2;
    }

    /* compiled from: ScreenSuccess.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002¨\u0006\n"}, d2 = {"Lcom/moneyfarm/ui/ScreenSuccess$Companion;", "", "<init>", "()V", "checkVisibility", "", "contentWrapper", "Landroid/view/ViewGroup;", "view", "Landroid/view/View;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void checkVisibility(ViewGroup contentWrapper, View view) {
            view.setVisibility(contentWrapper.getChildCount() > 0 ? 0 : 8);
        }
    }

    public final void setupToolbar(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        MfAbsFragment.INSTANCE.setupToolbar(fragment, getToolbar(), null, false);
    }

    private final Toolbar getToolbar() {
        return (Toolbar) findViewById(R.id.toolbar);
    }

    public final void showToolbar(boolean show) {
        Toolbar toolbar = getToolbar();
        if (toolbar != null) {
            toolbar.setVisibility(show ? 0 : 8);
        }
    }

    private final void checkDividersVisibility() {
        this.bindingHeader.dividerIconTitle.setVisibility((this.bindingHeader.icon.getVisibility() == 0 && (this.bindingHeaderText.title.getVisibility() == 0 || this.bindingHeaderText.subtitle.getVisibility() == 0)) ? 0 : 8);
        this.bindingHeaderText.titleDivider.setVisibility((this.bindingHeaderText.title.getVisibility() == 0 && this.bindingHeaderText.subtitle.getVisibility() == 0) ? 0 : 8);
    }

    public final void setIcon(int resId) {
        this.binding.toolbarIcon.setVisibility(resId != 0 ? 4 : 0);
        this.binding.header.setIcon(resId, 1);
        checkDividersVisibility();
    }

    public static /* synthetic */ void setTitle$default(ScreenSuccess screenSuccess, CharSequence charSequence, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 3;
        }
        screenSuccess.setTitle(charSequence, i);
    }

    public final void setTitle(CharSequence txt, int textGravity) {
        this.binding.header.setTitle(txt, textGravity);
        checkDividersVisibility();
    }

    public static /* synthetic */ void setSubtitle$default(ScreenSuccess screenSuccess, CharSequence charSequence, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 3;
        }
        screenSuccess.setSubtitle(charSequence, i);
    }

    public final void setSubtitle(CharSequence txt, int textGravity) {
        this.binding.header.setSubtitle(txt, textGravity);
        checkDividersVisibility();
    }

    public final void setButton(CharSequence txt, View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.binding.button.setVisibility((txt == null || txt.length() <= 0) ? 8 : 0);
        ButtonSimple.setText$default(this.binding.button, txt, false, 2, null);
        this.binding.button.setOnClickListener(listener);
    }

    public final ButtonSimple getButton() {
        ButtonSimple button = this.binding.button;
        Intrinsics.checkNotNullExpressionValue(button, "button");
        return button;
    }

    public final void setContent(View child) {
        this.binding.contentWrapper.removeAllViews();
        if (child == null) {
            Companion companion = INSTANCE;
            LinearLayout contentWrapper = this.binding.contentWrapper;
            Intrinsics.checkNotNullExpressionValue(contentWrapper, "contentWrapper");
            CardView contentWrapperCard = this.binding.contentWrapperCard;
            Intrinsics.checkNotNullExpressionValue(contentWrapperCard, "contentWrapperCard");
            companion.checkVisibility(contentWrapper, contentWrapperCard);
            return;
        }
        addContent(child);
    }

    public final void addContent(View child) {
        Intrinsics.checkNotNullParameter(child, "child");
        this.binding.contentWrapper.addView(child);
        Companion companion = INSTANCE;
        LinearLayout contentWrapper = this.binding.contentWrapper;
        Intrinsics.checkNotNullExpressionValue(contentWrapper, "contentWrapper");
        CardView contentWrapperCard = this.binding.contentWrapperCard;
        Intrinsics.checkNotNullExpressionValue(contentWrapperCard, "contentWrapperCard");
        companion.checkVisibility(contentWrapper, contentWrapperCard);
    }

    public static /* synthetic */ void addContentToWrapperNoCard$default(ScreenSuccess screenSuccess, View view, int i, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 2) != 0) {
            i = 0;
        }
        if ((i5 & 4) != 0) {
            i2 = 0;
        }
        if ((i5 & 8) != 0) {
            i3 = 0;
        }
        if ((i5 & 16) != 0) {
            i4 = 0;
        }
        screenSuccess.addContentToWrapperNoCard(view, i, i2, i3, i4);
    }

    public final void addContentToWrapperNoCard(View child, int marginLeftRes, int marginTopRes, int marginRightRes, int marginBottomRes) {
        Intrinsics.checkNotNullParameter(child, "child");
        this.binding.contentWrapperNoCard.addView(child);
        if (marginLeftRes != 0) {
            ViewGroup.LayoutParams layoutParams = child.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = this.binding.contentWrapperNoCard.getResources().getDimensionPixelSize(marginLeftRes);
        }
        if (marginTopRes != 0) {
            ViewGroup.LayoutParams layoutParams2 = child.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = this.binding.contentWrapperNoCard.getResources().getDimensionPixelSize(marginTopRes);
        }
        if (marginRightRes != 0) {
            ViewGroup.LayoutParams layoutParams3 = child.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams3).rightMargin = this.binding.contentWrapperNoCard.getResources().getDimensionPixelSize(marginRightRes);
        }
        if (marginBottomRes != 0) {
            ViewGroup.LayoutParams layoutParams4 = child.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams4, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams4).bottomMargin = this.binding.contentWrapperNoCard.getResources().getDimensionPixelSize(marginBottomRes);
        }
        Companion companion = INSTANCE;
        LinearLayout contentWrapperNoCard = this.binding.contentWrapperNoCard;
        Intrinsics.checkNotNullExpressionValue(contentWrapperNoCard, "contentWrapperNoCard");
        LinearLayout contentWrapperNoCard2 = this.binding.contentWrapperNoCard;
        Intrinsics.checkNotNullExpressionValue(contentWrapperNoCard2, "contentWrapperNoCard");
        companion.checkVisibility(contentWrapperNoCard, contentWrapperNoCard2);
    }

    public final ContentCard addCard() {
        Context context = this.binding.contentWrapperNoCard.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ContentCard contentCard = new ContentCard(context);
        addContentToWrapperNoCard$default(this, contentCard, 0, 0, 0, 0, 30, null);
        return contentCard;
    }
}
