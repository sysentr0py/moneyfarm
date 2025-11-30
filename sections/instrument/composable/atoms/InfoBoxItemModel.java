package com.moneyfarm.sections.instrument.composable.atoms;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InformationBoxSectionComponent.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u001a\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0013J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0013J\t\u0010\u001e\u001a\u00020\tHÆ\u0003J\u0011\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0003JV\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0001¢\u0006\u0002\u0010!J\u0013\u0010\"\u001a\u00020\t2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020\u0006HÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006&"}, d2 = {"Lcom/moneyfarm/sections/instrument/composable/atoms/InfoBoxItemModel;", "", "title", "", "value", "labelColorRes", "", "valueColorRes", "valueSensitive", "", "infoAction", "Lkotlin/Function0;", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;ZLkotlin/jvm/functions/Function0;)V", "getTitle", "()Ljava/lang/String;", "getValue", "getLabelColorRes", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getValueColorRes", "getValueSensitive", "()Z", "getInfoAction", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;ZLkotlin/jvm/functions/Function0;)Lcom/moneyfarm/sections/instrument/composable/atoms/InfoBoxItemModel;", "equals", Request.JsonKeys.OTHER, "hashCode", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class InfoBoxItemModel {
    public static final int $stable = 0;
    private final Function0<Unit> infoAction;
    private final Integer labelColorRes;
    private final String title;
    private final String value;
    private final Integer valueColorRes;
    private final boolean valueSensitive;

    public static /* synthetic */ InfoBoxItemModel copy$default(InfoBoxItemModel infoBoxItemModel, String str, String str2, Integer num, Integer num2, boolean z, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            str = infoBoxItemModel.title;
        }
        if ((i & 2) != 0) {
            str2 = infoBoxItemModel.value;
        }
        if ((i & 4) != 0) {
            num = infoBoxItemModel.labelColorRes;
        }
        if ((i & 8) != 0) {
            num2 = infoBoxItemModel.valueColorRes;
        }
        if ((i & 16) != 0) {
            z = infoBoxItemModel.valueSensitive;
        }
        if ((i & 32) != 0) {
            function0 = infoBoxItemModel.infoAction;
        }
        boolean z2 = z;
        Function0 function02 = function0;
        return infoBoxItemModel.copy(str, str2, num, num2, z2, function02);
    }

    /* renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component2, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    /* renamed from: component3, reason: from getter */
    public final Integer getLabelColorRes() {
        return this.labelColorRes;
    }

    /* renamed from: component4, reason: from getter */
    public final Integer getValueColorRes() {
        return this.valueColorRes;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getValueSensitive() {
        return this.valueSensitive;
    }

    public final Function0<Unit> component6() {
        return this.infoAction;
    }

    public final InfoBoxItemModel copy(String title, String value, Integer labelColorRes, Integer valueColorRes, boolean valueSensitive, Function0<Unit> infoAction) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(value, "value");
        return new InfoBoxItemModel(title, value, labelColorRes, valueColorRes, valueSensitive, infoAction);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InfoBoxItemModel)) {
            return false;
        }
        InfoBoxItemModel infoBoxItemModel = (InfoBoxItemModel) other;
        return Intrinsics.areEqual(this.title, infoBoxItemModel.title) && Intrinsics.areEqual(this.value, infoBoxItemModel.value) && Intrinsics.areEqual(this.labelColorRes, infoBoxItemModel.labelColorRes) && Intrinsics.areEqual(this.valueColorRes, infoBoxItemModel.valueColorRes) && this.valueSensitive == infoBoxItemModel.valueSensitive && Intrinsics.areEqual(this.infoAction, infoBoxItemModel.infoAction);
    }

    public int hashCode() {
        int hashCode = ((this.title.hashCode() * 31) + this.value.hashCode()) * 31;
        Integer num = this.labelColorRes;
        int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.valueColorRes;
        int hashCode3 = (((hashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31) + Boolean.hashCode(this.valueSensitive)) * 31;
        Function0<Unit> function0 = this.infoAction;
        return hashCode3 + (function0 != null ? function0.hashCode() : 0);
    }

    public String toString() {
        return "InfoBoxItemModel(title=" + this.title + ", value=" + this.value + ", labelColorRes=" + this.labelColorRes + ", valueColorRes=" + this.valueColorRes + ", valueSensitive=" + this.valueSensitive + ", infoAction=" + this.infoAction + ")";
    }

    public InfoBoxItemModel(String title, String value, Integer num, Integer num2, boolean z, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(value, "value");
        this.title = title;
        this.value = value;
        this.labelColorRes = num;
        this.valueColorRes = num2;
        this.valueSensitive = z;
        this.infoAction = function0;
    }

    public /* synthetic */ InfoBoxItemModel(String str, String str2, Integer num, Integer num2, boolean z, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? null : num, (i & 8) != 0 ? null : num2, (i & 16) != 0 ? false : z, (i & 32) != 0 ? null : function0);
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getValue() {
        return this.value;
    }

    public final Integer getLabelColorRes() {
        return this.labelColorRes;
    }

    public final Integer getValueColorRes() {
        return this.valueColorRes;
    }

    public final boolean getValueSensitive() {
        return this.valueSensitive;
    }

    public final Function0<Unit> getInfoAction() {
        return this.infoAction;
    }
}
