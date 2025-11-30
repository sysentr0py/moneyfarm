package com.moneyfarm.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import com.moneyfarm.databinding.UiComponentOnboardingContentBinding;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ui.Bubble;
import com.moneyfarm.ui.OnBoardingContentItem;
import defpackage.isNotAttached;
import io.sentry.Session;
import io.sentry.rrweb.RRWebVideoEvent;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OnBoardingContent.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001fB'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\f\u001a\u00020\rH\u0002J2\u0010\u000e\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u0007J;\u0010\u0016\u001a\u00020\r2\n\b\u0003\u0010\u0017\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\u0018\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\u0019\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\u001a\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\u001bJ0\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0007H\u0014R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/moneyfarm/ui/OnBoardingContent;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/moneyfarm/databinding/UiComponentOnboardingContentBinding;", "alignBulletConnector", "", "setContent", "bubbleTitle", "", "bubbleMarkdown", "content", "", "Lcom/moneyfarm/ui/OnBoardingContent$ContentWrapper;", "contentDivider", "setContentPadding", RRWebVideoEvent.JsonKeys.LEFT, RRWebVideoEvent.JsonKeys.TOP, "right", "bottom", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "onLayout", "changed", "", "ContentWrapper", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class OnBoardingContent extends FrameLayout {
    public static final int $stable = 8;
    private final UiComponentOnboardingContentBinding binding;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OnBoardingContent(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OnBoardingContent(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnBoardingContent(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        UiComponentOnboardingContentBinding inflate = UiComponentOnboardingContentBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
    }

    public /* synthetic */ OnBoardingContent(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* compiled from: OnBoardingContent.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/ui/OnBoardingContent$ContentWrapper;", "", "style", "Lcom/moneyfarm/ui/OnBoardingContentItem$Style;", "bulletTxt", "", "titleTxt", "subtitleTxt", "onClick", "Lkotlin/Function0;", "", "<init>", "(Lcom/moneyfarm/ui/OnBoardingContentItem$Style;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lkotlin/jvm/functions/Function0;)V", "getStyle", "()Lcom/moneyfarm/ui/OnBoardingContentItem$Style;", "getBulletTxt", "()Ljava/lang/CharSequence;", "getTitleTxt", "getSubtitleTxt", "getOnClick", "()Lkotlin/jvm/functions/Function0;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class ContentWrapper {
        public static final int $stable = 8;
        private final CharSequence bulletTxt;
        private final Function0<Unit> onClick;
        private final OnBoardingContentItem.Style style;
        private final CharSequence subtitleTxt;
        private final CharSequence titleTxt;

        public ContentWrapper(OnBoardingContentItem.Style style, CharSequence bulletTxt, CharSequence titleTxt, CharSequence charSequence, Function0<Unit> function0) {
            Intrinsics.checkNotNullParameter(style, "style");
            Intrinsics.checkNotNullParameter(bulletTxt, "bulletTxt");
            Intrinsics.checkNotNullParameter(titleTxt, "titleTxt");
            this.style = style;
            this.bulletTxt = bulletTxt;
            this.titleTxt = titleTxt;
            this.subtitleTxt = charSequence;
            this.onClick = function0;
        }

        public /* synthetic */ ContentWrapper(OnBoardingContentItem.Style style, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(style, charSequence, charSequence2, (i & 8) != 0 ? null : charSequence3, (i & 16) != 0 ? null : function0);
        }

        public final CharSequence getBulletTxt() {
            return this.bulletTxt;
        }

        public final Function0<Unit> getOnClick() {
            return this.onClick;
        }

        public final OnBoardingContentItem.Style getStyle() {
            return this.style;
        }

        public final CharSequence getSubtitleTxt() {
            return this.subtitleTxt;
        }

        public final CharSequence getTitleTxt() {
            return this.titleTxt;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void alignBulletConnector() {
        int childCount = this.binding.onboardingContentContainer.getChildCount();
        LinearLayout linearLayout = this.binding.onboardingContentContainer;
        int left = linearLayout.getLeft() + linearLayout.getPaddingLeft();
        if (childCount <= 0) {
            return;
        }
        View childAt = this.binding.onboardingContentContainer.getChildAt(0);
        OnBoardingContentItem onBoardingContentItem = childAt instanceof OnBoardingContentItem ? (OnBoardingContentItem) childAt : null;
        if (onBoardingContentItem == null) {
            return;
        }
        View childAt2 = this.binding.onboardingContentContainer.getChildAt(childCount - 1);
        OnBoardingContentItem onBoardingContentItem2 = childAt2 instanceof OnBoardingContentItem ? (OnBoardingContentItem) childAt2 : null;
        if (onBoardingContentItem2 == null) {
            return;
        }
        int alignBulletConnector$getTop = alignBulletConnector$getTop(this, onBoardingContentItem);
        int alignBulletConnector$getTop2 = alignBulletConnector$getTop(this, onBoardingContentItem2) - alignBulletConnector$getTop;
        int alignBulletConnector$getLeft = alignBulletConnector$getLeft(left, this, onBoardingContentItem);
        if (alignBulletConnector$getTop == 0 && alignBulletConnector$getTop2 == 0) {
            postDelayed(new Runnable() { // from class: com.moneyfarm.ui.OnBoardingContent$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    OnBoardingContent.this.alignBulletConnector();
                }
            }, 50L);
            return;
        }
        ViewGroup.LayoutParams layoutParams = this.binding.onboardingContentBulletConnector.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams == null) {
            return;
        }
        marginLayoutParams.topMargin = alignBulletConnector$getTop;
        marginLayoutParams.height = alignBulletConnector$getTop2;
        marginLayoutParams.leftMargin = alignBulletConnector$getLeft;
        this.binding.onboardingContentBulletConnector.setLayoutParams(marginLayoutParams);
    }

    private static final int alignBulletConnector$getTop$getParentTop(OnBoardingContent onBoardingContent, View view) {
        if (view == null || Intrinsics.areEqual(view, onBoardingContent.binding.onboardingContentContainer)) {
            return 0;
        }
        int top = view.getTop();
        Object parent = view.getParent();
        return top + alignBulletConnector$getTop$getParentTop(onBoardingContent, parent instanceof View ? (View) parent : null);
    }

    private static final int alignBulletConnector$getTop(OnBoardingContent onBoardingContent, OnBoardingContentItem onBoardingContentItem) {
        int top = onBoardingContentItem.getBullet().getTop() + (onBoardingContentItem.getBullet().getHeight() / 2);
        Object parent = onBoardingContentItem.getBullet().getParent();
        return top + alignBulletConnector$getTop$getParentTop(onBoardingContent, parent instanceof View ? (View) parent : null);
    }

    private static final int alignBulletConnector$getLeft(int i, OnBoardingContent onBoardingContent, OnBoardingContentItem onBoardingContentItem) {
        return i + ((int) ((onBoardingContentItem.getBullet().getLeft() + (onBoardingContentItem.getBullet().getWidth() / 2.0f)) - (onBoardingContent.binding.onboardingContentBulletConnector.getWidth() / 2.0f)));
    }

    public static /* synthetic */ void setContent$default(OnBoardingContent onBoardingContent, String str, String str2, List list, int i, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            i = R.drawable.divider_transparent_32dp;
        }
        onBoardingContent.setContent(str, str2, list, i);
    }

    public final void setContent(String bubbleTitle, String bubbleMarkdown, List<ContentWrapper> content, int contentDivider) {
        String str;
        int i;
        Intrinsics.checkNotNullParameter(content, "content");
        Bubble bubble = this.binding.onboardingContentBubble;
        Bubble bubble2 = this.binding.onboardingContentBubble;
        String str2 = bubbleTitle;
        if ((str2 == null || str2.length() == 0) && ((str = bubbleMarkdown) == null || str.length() == 0)) {
            i = 8;
        } else {
            bubble.setAvatar(Bubble.Avatar.MaleCRM);
            bubble.setTitle(str2);
            bubble.setMarkdown(bubbleMarkdown);
            i = 0;
        }
        bubble2.setVisibility(i);
        LinearLayout linearLayout = this.binding.onboardingContentContainer;
        linearLayout.setDividerDrawable(ContextCompat.getDrawable(linearLayout.getContext(), contentDivider));
        linearLayout.removeAllViews();
        for (ContentWrapper contentWrapper : content) {
            Context context = linearLayout.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            OnBoardingContentItem onBoardingContentItem = new OnBoardingContentItem(context, null, 0, 6, null);
            onBoardingContentItem.setContent(contentWrapper.getStyle(), contentWrapper.getBulletTxt(), contentWrapper.getTitleTxt(), contentWrapper.getSubtitleTxt(), contentWrapper.getOnClick());
            linearLayout.addView(onBoardingContentItem);
        }
        alignBulletConnector();
    }

    public static /* synthetic */ void setContentPadding$default(OnBoardingContent onBoardingContent, Integer num, Integer num2, Integer num3, Integer num4, int i, Object obj) {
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
        onBoardingContent.setContentPadding(num, num2, num3, num4);
    }

    public final void setContentPadding(Integer left, Integer top, Integer right, Integer bottom) {
        LinearLayout onboardingContentContainer = this.binding.onboardingContentContainer;
        Intrinsics.checkNotNullExpressionValue(onboardingContentContainer, "onboardingContentContainer");
        isNotAttached.setPaddingRes(onboardingContentContainer, left, top, right, bottom);
        alignBulletConnector();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean changed, int left, int top, int right, int bottom) {
        super.onLayout(changed, left, top, right, bottom);
        if (changed) {
            alignBulletConnector();
        }
    }
}
