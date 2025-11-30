package com.moneyfarm.ui.common;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineDataSet;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.moneyfarm.R;
import com.moneyfarm.ds.DSExtensionsKt;
import io.sentry.protocol.Request;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LineChartDataSet.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0013B@\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\r¢\u0006\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0010\u001a\n \u0012*\u0004\u0018\u00010\u00110\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/ui/common/LineChartDataSet;", "Lcom/github/mikephil/charting/data/LineDataSet;", "context", "Landroid/content/Context;", RemoteConfigConstants.ResponseFieldKey.ENTRIES, "", "Lcom/github/mikephil/charting/data/Entry;", "label", "", "configDsl", "Lkotlin/Function1;", "Lcom/moneyfarm/ui/common/LineChartDataSet$LineChartDataSetConfig;", "", "Lkotlin/ExtensionFunctionType;", "<init>", "(Landroid/content/Context;Ljava/util/List;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "resources", "Landroid/content/res/Resources;", "kotlin.jvm.PlatformType", "LineChartDataSetConfig", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class LineChartDataSet extends LineDataSet {
    public static final int $stable = 8;
    private final Resources resources;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LineChartDataSet(Context context, List<? extends Entry> entries, String str, Function1<? super LineChartDataSetConfig, Unit> configDsl) {
        super(entries, str);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(entries, "entries");
        Intrinsics.checkNotNullParameter(configDsl, "configDsl");
        Resources resources = context.getResources();
        this.resources = resources;
        LineChartDataSetConfig lineChartDataSetConfig = new LineChartDataSetConfig(false, 0, 0, null, null, null, 63, null);
        configDsl.invoke(lineChartDataSetConfig);
        int i = DSExtensionsKt.tokenToColor(context, lineChartDataSetConfig.getLineColorRes());
        setDrawHorizontalHighlightIndicator(false);
        setDrawVerticalHighlightIndicator(lineChartDataSetConfig.getHighlight());
        enableDashedHighlightLine(resources.getDimension(R.dimen.ChartHighlightLineDashSize), resources.getDimension(R.dimen.ChartHighlightLineDashGap), 0.0f);
        setHighlightLineWidth(resources.getDimension(R.dimen.ChartHighlightLineWidth));
        setHighLightColor(DSExtensionsKt.tokenToColor(context, com.moneyfarm.designSystem.R.color.AccentBasePrimaryRegular));
        setMode(lineChartDataSetConfig.getLineDataSetMode());
        setCubicIntensity(0.2f);
        setDrawCircles(false);
        setCircleColor(i);
        setDrawCircleHole(false);
        setCircleRadius(0.0f);
        setHighlightEnabled(lineChartDataSetConfig.getHighlight());
        setDrawValues(false);
        Drawable fillDrawable = lineChartDataSetConfig.getFillDrawable();
        if (fillDrawable != null) {
            setDrawFilled(true);
            setFillDrawable(fillDrawable);
        } else {
            Integer fillColorRes = lineChartDataSetConfig.getFillColorRes();
            if (fillColorRes != null) {
                int intValue = fillColorRes.intValue();
                setDrawFilled(true);
                setFillColor(DSExtensionsKt.tokenToColor(context, intValue));
            } else {
                setDrawFilled(false);
            }
        }
        setColor(i);
        setLineWidth(resources.getDimension(lineChartDataSetConfig.getLineWidth()));
    }

    /* compiled from: LineChartDataSet.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003J\t\u0010(\u001a\u00020\bHÆ\u0003J\u0010\u0010)\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u001dJ\u000b\u0010*\u001a\u0004\u0018\u00010\u000bHÆ\u0003JN\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0003\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0002\u0010,J\u0013\u0010-\u001a\u00020\u00032\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010/\u001a\u00020\u0005HÖ\u0001J\t\u00100\u001a\u000201HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0013\"\u0004\b\u0017\u0010\u0015R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010 \u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u00062"}, d2 = {"Lcom/moneyfarm/ui/common/LineChartDataSet$LineChartDataSetConfig;", "", "highlight", "", "lineColorRes", "", "lineWidth", "lineDataSetMode", "Lcom/github/mikephil/charting/data/LineDataSet$Mode;", "fillColorRes", "fillDrawable", "Landroid/graphics/drawable/Drawable;", "<init>", "(ZIILcom/github/mikephil/charting/data/LineDataSet$Mode;Ljava/lang/Integer;Landroid/graphics/drawable/Drawable;)V", "getHighlight", "()Z", "setHighlight", "(Z)V", "getLineColorRes", "()I", "setLineColorRes", "(I)V", "getLineWidth", "setLineWidth", "getLineDataSetMode", "()Lcom/github/mikephil/charting/data/LineDataSet$Mode;", "setLineDataSetMode", "(Lcom/github/mikephil/charting/data/LineDataSet$Mode;)V", "getFillColorRes", "()Ljava/lang/Integer;", "setFillColorRes", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getFillDrawable", "()Landroid/graphics/drawable/Drawable;", "setFillDrawable", "(Landroid/graphics/drawable/Drawable;)V", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(ZIILcom/github/mikephil/charting/data/LineDataSet$Mode;Ljava/lang/Integer;Landroid/graphics/drawable/Drawable;)Lcom/moneyfarm/ui/common/LineChartDataSet$LineChartDataSetConfig;", "equals", Request.JsonKeys.OTHER, "hashCode", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* data */ class LineChartDataSetConfig {
        public static final int $stable = 8;
        private Integer fillColorRes;
        private Drawable fillDrawable;
        private boolean highlight;
        private int lineColorRes;
        private LineDataSet.Mode lineDataSetMode;
        private int lineWidth;

        public LineChartDataSetConfig() {
            this(false, 0, 0, null, null, null, 63, null);
        }

        public static /* synthetic */ LineChartDataSetConfig copy$default(LineChartDataSetConfig lineChartDataSetConfig, boolean z, int i, int i2, LineDataSet.Mode mode, Integer num, Drawable drawable, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                z = lineChartDataSetConfig.highlight;
            }
            if ((i3 & 2) != 0) {
                i = lineChartDataSetConfig.lineColorRes;
            }
            if ((i3 & 4) != 0) {
                i2 = lineChartDataSetConfig.lineWidth;
            }
            if ((i3 & 8) != 0) {
                mode = lineChartDataSetConfig.lineDataSetMode;
            }
            if ((i3 & 16) != 0) {
                num = lineChartDataSetConfig.fillColorRes;
            }
            if ((i3 & 32) != 0) {
                drawable = lineChartDataSetConfig.fillDrawable;
            }
            Integer num2 = num;
            Drawable drawable2 = drawable;
            return lineChartDataSetConfig.copy(z, i, i2, mode, num2, drawable2);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getHighlight() {
            return this.highlight;
        }

        /* renamed from: component2, reason: from getter */
        public final int getLineColorRes() {
            return this.lineColorRes;
        }

        /* renamed from: component3, reason: from getter */
        public final int getLineWidth() {
            return this.lineWidth;
        }

        /* renamed from: component4, reason: from getter */
        public final LineDataSet.Mode getLineDataSetMode() {
            return this.lineDataSetMode;
        }

        /* renamed from: component5, reason: from getter */
        public final Integer getFillColorRes() {
            return this.fillColorRes;
        }

        /* renamed from: component6, reason: from getter */
        public final Drawable getFillDrawable() {
            return this.fillDrawable;
        }

        public final LineChartDataSetConfig copy(boolean highlight, int lineColorRes, int lineWidth, LineDataSet.Mode lineDataSetMode, Integer fillColorRes, Drawable fillDrawable) {
            Intrinsics.checkNotNullParameter(lineDataSetMode, "lineDataSetMode");
            return new LineChartDataSetConfig(highlight, lineColorRes, lineWidth, lineDataSetMode, fillColorRes, fillDrawable);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LineChartDataSetConfig)) {
                return false;
            }
            LineChartDataSetConfig lineChartDataSetConfig = (LineChartDataSetConfig) other;
            return this.highlight == lineChartDataSetConfig.highlight && this.lineColorRes == lineChartDataSetConfig.lineColorRes && this.lineWidth == lineChartDataSetConfig.lineWidth && this.lineDataSetMode == lineChartDataSetConfig.lineDataSetMode && Intrinsics.areEqual(this.fillColorRes, lineChartDataSetConfig.fillColorRes) && Intrinsics.areEqual(this.fillDrawable, lineChartDataSetConfig.fillDrawable);
        }

        public int hashCode() {
            int hashCode = ((((((Boolean.hashCode(this.highlight) * 31) + Integer.hashCode(this.lineColorRes)) * 31) + Integer.hashCode(this.lineWidth)) * 31) + this.lineDataSetMode.hashCode()) * 31;
            Integer num = this.fillColorRes;
            int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
            Drawable drawable = this.fillDrawable;
            return hashCode2 + (drawable != null ? drawable.hashCode() : 0);
        }

        public String toString() {
            return "LineChartDataSetConfig(highlight=" + this.highlight + ", lineColorRes=" + this.lineColorRes + ", lineWidth=" + this.lineWidth + ", lineDataSetMode=" + this.lineDataSetMode + ", fillColorRes=" + this.fillColorRes + ", fillDrawable=" + this.fillDrawable + ")";
        }

        public LineChartDataSetConfig(boolean z, int i, int i2, LineDataSet.Mode lineDataSetMode, Integer num, Drawable drawable) {
            Intrinsics.checkNotNullParameter(lineDataSetMode, "lineDataSetMode");
            this.highlight = z;
            this.lineColorRes = i;
            this.lineWidth = i2;
            this.lineDataSetMode = lineDataSetMode;
            this.fillColorRes = num;
            this.fillDrawable = drawable;
        }

        public final boolean getHighlight() {
            return this.highlight;
        }

        public final void setHighlight(boolean z) {
            this.highlight = z;
        }

        /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
            java.lang.NullPointerException
            */
        public /* synthetic */ LineChartDataSetConfig(boolean r2, int r3, int r4, com.github.mikephil.charting.data.LineDataSet.Mode r5, java.lang.Integer r6, android.graphics.drawable.Drawable r7, int r8, kotlin.jvm.internal.DefaultConstructorMarker r9) {
            /*
                r1 = this;
                r9 = r8 & 1
                if (r9 == 0) goto L5
                r2 = 0
            L5:
                r9 = r8 & 2
                if (r9 == 0) goto Lb
                int r3 = com.moneyfarm.designSystem.R.color.ChartPrimaryMain
            Lb:
                r9 = r8 & 4
                if (r9 == 0) goto L11
                int r4 = com.moneyfarm.R.dimen.dp1
            L11:
                r9 = r8 & 8
                if (r9 == 0) goto L17
                com.github.mikephil.charting.data.LineDataSet$Mode r5 = com.github.mikephil.charting.data.LineDataSet.Mode.HORIZONTAL_BEZIER
            L17:
                r9 = r8 & 16
                r0 = 0
                if (r9 == 0) goto L1d
                r6 = r0
            L1d:
                r8 = r8 & 32
                if (r8 == 0) goto L29
                r9 = r0
                r7 = r5
                r8 = r6
                r5 = r3
                r6 = r4
                r3 = r1
                r4 = r2
                goto L30
            L29:
                r9 = r7
                r8 = r6
                r6 = r4
                r7 = r5
                r4 = r2
                r5 = r3
                r3 = r1
            L30:
                r3.<init>(r4, r5, r6, r7, r8, r9)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.moneyfarm.ui.common.LineChartDataSet.LineChartDataSetConfig.<init>(boolean, int, int, com.github.mikephil.charting.data.LineDataSet$Mode, java.lang.Integer, android.graphics.drawable.Drawable, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
        }

        public final int getLineColorRes() {
            return this.lineColorRes;
        }

        public final void setLineColorRes(int i) {
            this.lineColorRes = i;
        }

        public final int getLineWidth() {
            return this.lineWidth;
        }

        public final void setLineWidth(int i) {
            this.lineWidth = i;
        }

        public final LineDataSet.Mode getLineDataSetMode() {
            return this.lineDataSetMode;
        }

        public final void setLineDataSetMode(LineDataSet.Mode mode) {
            Intrinsics.checkNotNullParameter(mode, "<set-?>");
            this.lineDataSetMode = mode;
        }

        public final Integer getFillColorRes() {
            return this.fillColorRes;
        }

        public final void setFillColorRes(Integer num) {
            this.fillColorRes = num;
        }

        public final Drawable getFillDrawable() {
            return this.fillDrawable;
        }

        public final void setFillDrawable(Drawable drawable) {
            this.fillDrawable = drawable;
        }
    }
}
