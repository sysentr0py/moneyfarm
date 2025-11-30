package com.moneyfarm.ds.composables.models;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.graphics.Color;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PieChartData.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B:\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0011\u0010\b\u001a\r\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0002\b\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\u0019\u0010\u001b\u001a\r\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0002\b\u000bHÆ\u0003¢\u0006\u0002\u0010\u0015JK\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u0013\b\u0002\u0010\b\u001a\r\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0002\b\u000bHÆ\u0001¢\u0006\u0002\u0010\u001dJ\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001e\u0010\b\u001a\r\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0002\b\u000b¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015¨\u0006$"}, d2 = {"Lcom/moneyfarm/ds/composables/models/PieChartData;", "", "title", "", "description", "formattedValue", "value", "", TypedValues.Custom.S_COLOR, "Lkotlin/Function0;", "Landroidx/compose/ui/graphics/Color;", "Landroidx/compose/runtime/Composable;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DLkotlin/jvm/functions/Function2;)V", "getTitle", "()Ljava/lang/String;", "getDescription", "getFormattedValue", "getValue", "()D", "getColor", "()Lkotlin/jvm/functions/Function2;", "Lkotlin/jvm/functions/Function2;", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DLkotlin/jvm/functions/Function2;)Lcom/moneyfarm/ds/composables/models/PieChartData;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class PieChartData {
    public static final int $stable = 0;
    private final Function2<Composer, Integer, Color> color;
    private final String description;
    private final String formattedValue;
    private final String title;
    private final double value;

    public static /* synthetic */ PieChartData copy$default(PieChartData pieChartData, String str, String str2, String str3, double d, Function2 function2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = pieChartData.title;
        }
        if ((i & 2) != 0) {
            str2 = pieChartData.description;
        }
        if ((i & 4) != 0) {
            str3 = pieChartData.formattedValue;
        }
        if ((i & 8) != 0) {
            d = pieChartData.value;
        }
        if ((i & 16) != 0) {
            function2 = pieChartData.color;
        }
        Function2 function22 = function2;
        String str4 = str3;
        return pieChartData.copy(str, str2, str4, d, function22);
    }

    /* renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component2, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* renamed from: component3, reason: from getter */
    public final String getFormattedValue() {
        return this.formattedValue;
    }

    /* renamed from: component4, reason: from getter */
    public final double getValue() {
        return this.value;
    }

    public final Function2<Composer, Integer, Color> component5() {
        return this.color;
    }

    public final PieChartData copy(String title, String description, String formattedValue, double value, Function2<? super Composer, ? super Integer, Color> color) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(formattedValue, "formattedValue");
        Intrinsics.checkNotNullParameter(color, "color");
        return new PieChartData(title, description, formattedValue, value, color);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PieChartData)) {
            return false;
        }
        PieChartData pieChartData = (PieChartData) other;
        return Intrinsics.areEqual(this.title, pieChartData.title) && Intrinsics.areEqual(this.description, pieChartData.description) && Intrinsics.areEqual(this.formattedValue, pieChartData.formattedValue) && Double.compare(this.value, pieChartData.value) == 0 && Intrinsics.areEqual(this.color, pieChartData.color);
    }

    public int hashCode() {
        return (((((((this.title.hashCode() * 31) + this.description.hashCode()) * 31) + this.formattedValue.hashCode()) * 31) + Double.hashCode(this.value)) * 31) + this.color.hashCode();
    }

    public String toString() {
        return "PieChartData(title=" + this.title + ", description=" + this.description + ", formattedValue=" + this.formattedValue + ", value=" + this.value + ", color=" + this.color + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PieChartData(String title, String description, String formattedValue, double d, Function2<? super Composer, ? super Integer, Color> color) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(formattedValue, "formattedValue");
        Intrinsics.checkNotNullParameter(color, "color");
        this.title = title;
        this.description = description;
        this.formattedValue = formattedValue;
        this.value = d;
        this.color = color;
    }

    public final Function2<Composer, Integer, Color> getColor() {
        return this.color;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getFormattedValue() {
        return this.formattedValue;
    }

    public final String getTitle() {
        return this.title;
    }

    public final double getValue() {
        return this.value;
    }
}
