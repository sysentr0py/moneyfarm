package com.moneyfarm.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.utils.CustomizationUtils;
import com.moneyfarm.databinding.UiComponentHeadlineFigureBinding;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import com.rudderstack.android.sdk.core.ReportManager;
import io.sentry.Session;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HeadlineFigure.kt */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 -2\u00020\u0001:\u0001-B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0016\u001a\u00020\u00172\b\b\u0001\u0010\u0018\u001a\u00020\u0007J\u0010\u0010\u0019\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bJ!\u0010\u001c\u001a\u00020\u00172\b\u0010\u001d\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\r¢\u0006\u0002\u0010\u001fJ\u0012\u0010 \u001a\u00020\u00172\b\b\u0001\u0010!\u001a\u00020\u0007H\u0002J!\u0010\"\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\r¢\u0006\u0002\u0010#J\u000e\u0010$\u001a\u00020\u00172\u0006\u0010%\u001a\u00020\rJ\u0016\u0010&\u001a\u00020\u00172\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00000(H\u0002J\u0016\u0010)\u001a\u00020\u00172\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00000(H\u0002J\u0012\u0010*\u001a\u00020\u00172\b\u0010+\u001a\u0004\u0018\u00010,H\u0016R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\u00020\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00000\u0015X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Lcom/moneyfarm/ui/HeadlineFigure;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "compactStyle", "defaultStyle", "compact", "", "getCompact", "()Z", "mBinding", "Lcom/moneyfarm/databinding/UiComponentHeadlineFigureBinding;", "mAmount", "Ljava/math/BigDecimal;", "mBoundFigures", "", "setLegendColorRes", "", "colorRes", "setLabel", "txt", "", "setAmount", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "blurEnabled", "(Ljava/math/BigDecimal;Ljava/lang/Boolean;)V", "setValueStyle", "style", "setValue", "(Ljava/lang/String;Ljava/lang/Boolean;)V", "setBlurSupport", ReportManager.METADATA_GZIP_KEY_IS_ENABLED, "bindHeadlineFigures", "others", "", "unbindHeadlineFigures", "setOnClickListener", "l", "Landroid/view/View$OnClickListener;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class HeadlineFigure extends FrameLayout {
    private static final double COMPACT_THRESHOLD = 1000000.0d;
    private final int compactStyle;
    private final int defaultStyle;
    private BigDecimal mAmount;
    private final UiComponentHeadlineFigureBinding mBinding;
    private final Set<HeadlineFigure> mBoundFigures;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HeadlineFigure(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HeadlineFigure(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeadlineFigure(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.compactStyle = R.style.H5;
        this.defaultStyle = R.style.H4;
        UiComponentHeadlineFigureBinding inflate = UiComponentHeadlineFigureBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.mBinding = inflate;
        this.mBoundFigures = new LinkedHashSet();
        setLegendColorRes(0);
        setOnClickListener(null);
    }

    public /* synthetic */ HeadlineFigure(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* compiled from: HeadlineFigure.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0004\u001a\u00020\u00052\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\u0007\"\u00020\b¢\u0006\u0002\u0010\tJ\u001f\u0010\n\u001a\u00020\u00052\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\u0007\"\u00020\b¢\u0006\u0002\u0010\tR\u000e\u0010\u000b\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/moneyfarm/ui/HeadlineFigure$Companion;", "", "<init>", "()V", "bind", "", "items", "", "Lcom/moneyfarm/ui/HeadlineFigure;", "([Lcom/moneyfarm/ui/HeadlineFigure;)V", "unbind", "COMPACT_THRESHOLD", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void bind(HeadlineFigure... items) {
            Intrinsics.checkNotNullParameter(items, "items");
            for (HeadlineFigure headlineFigure : items) {
                ArrayList arrayList = new ArrayList();
                for (HeadlineFigure headlineFigure2 : items) {
                    if (!Intrinsics.areEqual(headlineFigure2, headlineFigure)) {
                        arrayList.add(headlineFigure2);
                    }
                }
                headlineFigure.bindHeadlineFigures(arrayList);
            }
        }

        public final void unbind(HeadlineFigure... items) {
            Intrinsics.checkNotNullParameter(items, "items");
            for (HeadlineFigure headlineFigure : items) {
                ArrayList arrayList = new ArrayList();
                for (HeadlineFigure headlineFigure2 : items) {
                    if (!Intrinsics.areEqual(headlineFigure2, headlineFigure)) {
                        arrayList.add(headlineFigure2);
                    }
                }
                headlineFigure.unbindHeadlineFigures(arrayList);
            }
        }
    }

    private final boolean getCompact() {
        BigDecimal bigDecimal = this.mAmount;
        return (bigDecimal != null ? bigDecimal.doubleValue() : 0.0d) >= COMPACT_THRESHOLD;
    }

    public final void setLegendColorRes(int colorRes) {
        ImageView imageView = this.mBinding.headlineFigureLegend;
        if (colorRes == 0) {
            imageView.setVisibility(8);
            return;
        }
        Context context = this.mBinding.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        imageView.setColorFilter(DSExtensionsKt.tokenToColor(context, colorRes));
        imageView.setVisibility(0);
    }

    public final void setLabel(String txt) {
        this.mBinding.headlineFigureLabel.setText(txt);
    }

    public static /* synthetic */ void setAmount$default(HeadlineFigure headlineFigure, BigDecimal bigDecimal, Boolean bool, int i, Object obj) {
        if ((i & 2) != 0) {
            bool = null;
        }
        headlineFigure.setAmount(bigDecimal, bool);
    }

    public final void setAmount(BigDecimal amount, Boolean blurEnabled) {
        int i;
        setValue(MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, amount, false, null, 6, null), blurEnabled);
        this.mAmount = amount;
        if (this.mBoundFigures.isEmpty()) {
            return;
        }
        Set<HeadlineFigure> set = this.mBoundFigures;
        boolean compact = getCompact();
        Iterator<T> it = set.iterator();
        while (it.hasNext()) {
            compact = compact || ((HeadlineFigure) it.next()).getCompact();
        }
        if (compact) {
            i = this.compactStyle;
        } else {
            i = this.defaultStyle;
        }
        Iterator it2 = SetsKt.plus(this.mBoundFigures, this).iterator();
        while (it2.hasNext()) {
            ((HeadlineFigure) it2.next()).setValueStyle(i);
        }
    }

    private final void setValueStyle(int style) {
        BlurTextView headlineFigureValue = this.mBinding.headlineFigureValue;
        Intrinsics.checkNotNullExpressionValue(headlineFigureValue, "headlineFigureValue");
        DSExtensionsKt.setTextStyle(headlineFigureValue, Integer.valueOf(style));
    }

    public static /* synthetic */ void setValue$default(HeadlineFigure headlineFigure, String str, Boolean bool, int i, Object obj) {
        if ((i & 2) != 0) {
            bool = null;
        }
        headlineFigure.setValue(str, bool);
    }

    public final void setValue(String txt, Boolean blurEnabled) {
        this.mBinding.headlineFigureValue.setText(txt, blurEnabled);
        this.mAmount = null;
    }

    public final void setBlurSupport(boolean enabled) {
        this.mBinding.headlineFigureValue.setBlurSupport(enabled);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void bindHeadlineFigures(List<HeadlineFigure> others) {
        this.mBoundFigures.addAll(others);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void unbindHeadlineFigures(List<HeadlineFigure> others) {
        this.mBoundFigures.removeAll(others);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener l) {
        super.setOnClickListener(l);
        if (l == null) {
            setOnTouchListener(null);
            this.mBinding.headlineFigureUnderline.setVisibility(8);
        } else {
            CustomizationUtils.INSTANCE.setAlphaSelector(this);
            this.mBinding.headlineFigureUnderline.setVisibility(0);
        }
    }
}
