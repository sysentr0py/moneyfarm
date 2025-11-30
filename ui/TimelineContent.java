package com.moneyfarm.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.databinding.UiComponentTimelineContentBinding;
import io.sentry.Session;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TimelineContent.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0015B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\b\u0010\u000e\u001a\u00020\u000fH\u0002J\u001e\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\b\b\u0002\u0010\u0014\u001a\u00020\nR\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/ui/TimelineContent;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/moneyfarm/databinding/UiComponentTimelineContentBinding;", "alignBulletConnector", "", "setContent", "content", "", "Lcom/moneyfarm/ui/TimelineContent$ContentWrapper;", "selectedItem", "ContentWrapper", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class TimelineContent extends FrameLayout {
    public static final int $stable = 8;
    private final UiComponentTimelineContentBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimelineContent(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        UiComponentTimelineContentBinding inflate = UiComponentTimelineContentBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimelineContent(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        UiComponentTimelineContentBinding inflate = UiComponentTimelineContentBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimelineContent(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        UiComponentTimelineContentBinding inflate = UiComponentTimelineContentBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
    }

    /* compiled from: TimelineContent.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001BI\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/ui/TimelineContent$ContentWrapper;", "", "header", "", "title", "subtitle", "cta", "ctaCallback", "Lkotlin/Function0;", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "getHeader", "()Ljava/lang/String;", "getTitle", "getSubtitle", "getCta", "getCtaCallback", "()Lkotlin/jvm/functions/Function0;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class ContentWrapper {
        public static final int $stable = 0;
        private final String cta;
        private final Function0<Unit> ctaCallback;
        private final String header;
        private final String subtitle;
        private final String title;

        public ContentWrapper() {
            this(null, null, null, null, null, 31, null);
        }

        public ContentWrapper(String str, String str2, String str3, String str4, Function0<Unit> function0) {
            this.header = str;
            this.title = str2;
            this.subtitle = str3;
            this.cta = str4;
            this.ctaCallback = function0;
        }

        public /* synthetic */ ContentWrapper(String str, String str2, String str3, String str4, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : function0);
        }

        public final String getCta() {
            return this.cta;
        }

        public final Function0<Unit> getCtaCallback() {
            return this.ctaCallback;
        }

        public final String getHeader() {
            return this.header;
        }

        public final String getSubtitle() {
            return this.subtitle;
        }

        public final String getTitle() {
            return this.title;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void alignBulletConnector() {
        int childCount = this.binding.container.getChildCount();
        if (childCount <= 0) {
            return;
        }
        View childAt = this.binding.container.getChildAt(0);
        TimelineContentItem timelineContentItem = childAt instanceof TimelineContentItem ? (TimelineContentItem) childAt : null;
        if (timelineContentItem == null) {
            return;
        }
        View childAt2 = this.binding.container.getChildAt(childCount - 1);
        TimelineContentItem timelineContentItem2 = childAt2 instanceof TimelineContentItem ? (TimelineContentItem) childAt2 : null;
        if (timelineContentItem2 == null) {
            return;
        }
        int alignBulletConnector$getTop = alignBulletConnector$getTop(this, timelineContentItem);
        int alignBulletConnector$getTop2 = alignBulletConnector$getTop(this, timelineContentItem2) - alignBulletConnector$getTop;
        int alignBulletConnector$getLeft = alignBulletConnector$getLeft(this, timelineContentItem);
        if (alignBulletConnector$getTop == 0 && alignBulletConnector$getTop2 == 0) {
            postDelayed(new Runnable() { // from class: com.moneyfarm.ui.TimelineContent$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    TimelineContent.this.alignBulletConnector();
                }
            }, 50L);
            return;
        }
        ViewGroup.LayoutParams layoutParams = this.binding.bulletConnector.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams == null) {
            return;
        }
        marginLayoutParams.topMargin = alignBulletConnector$getTop;
        marginLayoutParams.height = alignBulletConnector$getTop2;
        marginLayoutParams.leftMargin = alignBulletConnector$getLeft;
        this.binding.bulletConnector.setLayoutParams(marginLayoutParams);
    }

    private static final int alignBulletConnector$getTop$getParentTop(TimelineContent timelineContent, View view) {
        if (view == null || Intrinsics.areEqual(view, timelineContent.binding.container)) {
            return 0;
        }
        int top = view.getTop();
        Object parent = view.getParent();
        return top + alignBulletConnector$getTop$getParentTop(timelineContent, parent instanceof View ? (View) parent : null);
    }

    private static final int alignBulletConnector$getTop(TimelineContent timelineContent, TimelineContentItem timelineContentItem) {
        int top = timelineContentItem.getBullet().getTop() + (timelineContentItem.getBullet().getHeight() / 2);
        Object parent = timelineContentItem.getBullet().getParent();
        return top + alignBulletConnector$getTop$getParentTop(timelineContent, parent instanceof View ? (View) parent : null);
    }

    private static final int alignBulletConnector$getLeft(TimelineContent timelineContent, TimelineContentItem timelineContentItem) {
        return (int) ((timelineContentItem.getBullet().getLeft() + (timelineContentItem.getBullet().getWidth() / 2.0f)) - (timelineContent.binding.bulletConnector.getWidth() / 2.0f));
    }

    public static /* synthetic */ void setContent$default(TimelineContent timelineContent, List list, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        timelineContent.setContent(list, i);
    }

    public final void setContent(List<ContentWrapper> content, int selectedItem) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.binding.container.removeAllViews();
        int i = 0;
        for (Object obj : content) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            ContentWrapper contentWrapper = (ContentWrapper) obj;
            Context context = this.binding.container.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            TimelineContentItem timelineContentItem = new TimelineContentItem(context);
            timelineContentItem.setHeader(contentWrapper.getHeader());
            timelineContentItem.setTitle(contentWrapper.getTitle());
            timelineContentItem.setSubtitle(contentWrapper.getSubtitle());
            timelineContentItem.setCta(contentWrapper.getCta(), contentWrapper.getCtaCallback());
            timelineContentItem.setBulletSelected(i == selectedItem);
            this.binding.container.addView(timelineContentItem);
            i = i2;
        }
        alignBulletConnector();
    }
}
