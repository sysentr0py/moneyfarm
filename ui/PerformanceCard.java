package com.moneyfarm.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.databinding.UiComponentPerformanceCardBinding;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.Unicons;
import io.sentry.Session;
import java.util.Calendar;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.text.lookup.StringLookupFactory;

/* compiled from: PerformanceCard.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001B'\b\u0005\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\u000e\u001a\u00020\u00072\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010J\b\u0010\u0011\u001a\u00020\u0012H&J\b\u0010\u0013\u001a\u00020\u0012H&R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r\u0082\u0001\u0002\u0014\u0015¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/ui/PerformanceCard;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/moneyfarm/databinding/UiComponentPerformanceCardBinding;", "getBinding", "()Lcom/moneyfarm/databinding/UiComponentPerformanceCardBinding;", "getYear", StringLookupFactory.KEY_DATE, "Ljava/util/Date;", "getMinChartYValue", "", "getMaxChartYValue", "Lcom/moneyfarm/ui/ExpectedPerformanceCard;", "Lcom/moneyfarm/ui/PastPerformanceCard;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public abstract class PerformanceCard extends FrameLayout {
    public static final int $stable = 8;
    private final UiComponentPerformanceCardBinding binding;

    private PerformanceCard(Context context) {
        this(context, null, 0, 6, null);
    }

    private PerformanceCard(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public /* synthetic */ PerformanceCard(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, attributeSet, i);
    }

    public /* synthetic */ PerformanceCard(Context context, AttributeSet attributeSet, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, attributeSet);
    }

    public /* synthetic */ PerformanceCard(Context context, DefaultConstructorMarker defaultConstructorMarker) {
        this(context);
    }

    public abstract float getMaxChartYValue();

    public abstract float getMinChartYValue();

    private PerformanceCard(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        UiComponentPerformanceCardBinding inflate = UiComponentPerformanceCardBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        ImageView imageView = inflate.imageViewChevron;
        Intrinsics.checkNotNull(imageView);
        imageView.setVisibility(0);
        DSExtensionsKt.setUniconsIconAndHideIfEmpty(imageView, HugeIcons.INSTANCE.getIcon("arrow-right-01"), Unicons.Common.AngleRight.getSize(), 0, R.color.InterfaceNeutralStrong);
    }

    public /* synthetic */ PerformanceCard(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i, null);
    }

    public final UiComponentPerformanceCardBinding getBinding() {
        return this.binding;
    }

    public static /* synthetic */ int getYear$default(PerformanceCard performanceCard, Date date, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getYear");
        }
        if ((i & 1) != 0) {
            date = null;
        }
        return performanceCard.getYear(date);
    }

    public final int getYear(Date date) {
        Calendar calendar = Calendar.getInstance();
        if (date != null) {
            calendar.setTime(date);
        }
        return calendar.get(1);
    }
}
