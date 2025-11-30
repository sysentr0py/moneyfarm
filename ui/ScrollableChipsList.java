package com.moneyfarm.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import com.moneyfarm.R;
import defpackage.isNotAttached;
import io.sentry.Session;
import io.sentry.rrweb.RRWebVideoEvent;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ScrollableChipsList.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0013\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001d\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB%\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\nJ\u0014\u0010\u0011\u001a\u00020\u000f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013J\u0016\u0010\u0015\u001a\u00020\u000f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0002J;\u0010\u0016\u001a\u00020\u000f2\n\b\u0003\u0010\u0017\u001a\u0004\u0018\u00010\n2\n\b\u0003\u0010\u0018\u001a\u0004\u0018\u00010\n2\n\b\u0003\u0010\u0019\u001a\u0004\u0018\u00010\n2\n\b\u0003\u0010\u001a\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u001bJ;\u0010\u001c\u001a\u00020\u000f2\n\b\u0003\u0010\u0017\u001a\u0004\u0018\u00010\n2\n\b\u0003\u0010\u0018\u001a\u0004\u0018\u00010\n2\n\b\u0003\u0010\u0019\u001a\u0004\u0018\u00010\n2\n\b\u0003\u0010\u001a\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u001bR\u000e\u0010\f\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/moneyfarm/ui/ScrollableChipsList;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", RRWebVideoEvent.JsonKeys.CONTAINER, "mLimit", "setLimit", "", "limit", "addContents", "views", "", "Lcom/moneyfarm/ui/SelectionBaseView;", "render", "setMarginRes", RRWebVideoEvent.JsonKeys.LEFT, RRWebVideoEvent.JsonKeys.TOP, "right", "bottom", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "setPaddingRes", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ScrollableChipsList extends LinearLayout {
    public static final int $stable = 8;
    private final LinearLayout container;
    private int mLimit;

    public ScrollableChipsList(Context context) {
        super(context);
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setId(R.id.ui_scrollable_chips_list);
        linearLayout.setOrientation(0);
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(linearLayout.getWidth(), -2));
        linearLayout.setShowDividers(2);
        linearLayout.setDividerDrawable(ContextCompat.getDrawable(linearLayout.getContext(), com.moneyfarm.designSystem.R.drawable.divider_transparent_8dp));
        this.container = linearLayout;
        setOrientation(1);
        setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        setGravity(80);
        this.mLimit = 3;
    }

    public ScrollableChipsList(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setId(R.id.ui_scrollable_chips_list);
        linearLayout.setOrientation(0);
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(linearLayout.getWidth(), -2));
        linearLayout.setShowDividers(2);
        linearLayout.setDividerDrawable(ContextCompat.getDrawable(linearLayout.getContext(), com.moneyfarm.designSystem.R.drawable.divider_transparent_8dp));
        this.container = linearLayout;
        setOrientation(1);
        setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        setGravity(80);
        this.mLimit = 3;
    }

    public ScrollableChipsList(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setId(R.id.ui_scrollable_chips_list);
        linearLayout.setOrientation(0);
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(linearLayout.getWidth(), -2));
        linearLayout.setShowDividers(2);
        linearLayout.setDividerDrawable(ContextCompat.getDrawable(linearLayout.getContext(), com.moneyfarm.designSystem.R.drawable.divider_transparent_8dp));
        this.container = linearLayout;
        setOrientation(1);
        setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        setGravity(80);
        this.mLimit = 3;
    }

    public final void setLimit(int limit) {
        this.mLimit = limit;
    }

    public final void addContents(List<? extends SelectionBaseView> views) {
        Intrinsics.checkNotNullParameter(views, "views");
        render(views);
    }

    private final void render(List<? extends SelectionBaseView> views) {
        int i;
        float f;
        int i2;
        if (views.isEmpty()) {
            return;
        }
        if (views.size() > this.mLimit) {
            f = 0.0f;
            i = -2;
            i2 = -2;
        } else {
            i = 0;
            f = 1.0f;
            i2 = -1;
        }
        this.container.getLayoutParams().width = i2;
        for (SelectionBaseView selectionBaseView : views) {
            selectionBaseView.setLayoutParams(new LinearLayout.LayoutParams(i, -2, f));
            this.container.addView(selectionBaseView);
        }
        if (views.size() > this.mLimit) {
            HorizontalScrollView horizontalScrollView = new HorizontalScrollView(getContext());
            horizontalScrollView.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
            horizontalScrollView.addView(this.container);
            addView(horizontalScrollView);
            return;
        }
        addView(this.container);
    }

    public static /* synthetic */ void setMarginRes$default(ScrollableChipsList scrollableChipsList, Integer num, Integer num2, Integer num3, Integer num4, int i, Object obj) {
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
        scrollableChipsList.setMarginRes(num, num2, num3, num4);
    }

    public final void setMarginRes(Integer left, Integer top, Integer right, Integer bottom) {
        isNotAttached.setMarginsRes(this.container, left, top, right, bottom);
    }

    public static /* synthetic */ void setPaddingRes$default(ScrollableChipsList scrollableChipsList, Integer num, Integer num2, Integer num3, Integer num4, int i, Object obj) {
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
        scrollableChipsList.setPaddingRes(num, num2, num3, num4);
    }

    public final void setPaddingRes(Integer left, Integer top, Integer right, Integer bottom) {
        isNotAttached.setPaddingRes(this.container, left, top, right, bottom);
    }
}
