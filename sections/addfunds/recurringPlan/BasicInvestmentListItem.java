package com.moneyfarm.sections.addfunds.recurringPlan;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RecurringPlanUiState.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003JC\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006 "}, d2 = {"Lcom/moneyfarm/sections/addfunds/recurringPlan/BasicInvestmentListItem;", "", "name", "", "icon", "iconPlaceholder", "", "amountFormatted", "onClick", "Lkotlin/Function0;", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Lkotlin/jvm/functions/Function0;)V", "getName", "()Ljava/lang/String;", "getIcon", "getIconPlaceholder", "()I", "getAmountFormatted", "getOnClick", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class BasicInvestmentListItem {
    public static final int $stable = 0;
    private final String amountFormatted;
    private final String icon;
    private final int iconPlaceholder;
    private final String name;
    private final Function0<Unit> onClick;

    public static /* synthetic */ BasicInvestmentListItem copy$default(BasicInvestmentListItem basicInvestmentListItem, String str, String str2, int i, String str3, Function0 function0, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = basicInvestmentListItem.name;
        }
        if ((i2 & 2) != 0) {
            str2 = basicInvestmentListItem.icon;
        }
        if ((i2 & 4) != 0) {
            i = basicInvestmentListItem.iconPlaceholder;
        }
        if ((i2 & 8) != 0) {
            str3 = basicInvestmentListItem.amountFormatted;
        }
        if ((i2 & 16) != 0) {
            function0 = basicInvestmentListItem.onClick;
        }
        Function0 function02 = function0;
        int i3 = i;
        return basicInvestmentListItem.copy(str, str2, i3, str3, function02);
    }

    /* renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: component2, reason: from getter */
    public final String getIcon() {
        return this.icon;
    }

    /* renamed from: component3, reason: from getter */
    public final int getIconPlaceholder() {
        return this.iconPlaceholder;
    }

    /* renamed from: component4, reason: from getter */
    public final String getAmountFormatted() {
        return this.amountFormatted;
    }

    public final Function0<Unit> component5() {
        return this.onClick;
    }

    public final BasicInvestmentListItem copy(String name, String icon, int iconPlaceholder, String amountFormatted, Function0<Unit> onClick) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(amountFormatted, "amountFormatted");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        return new BasicInvestmentListItem(name, icon, iconPlaceholder, amountFormatted, onClick);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BasicInvestmentListItem)) {
            return false;
        }
        BasicInvestmentListItem basicInvestmentListItem = (BasicInvestmentListItem) other;
        return Intrinsics.areEqual(this.name, basicInvestmentListItem.name) && Intrinsics.areEqual(this.icon, basicInvestmentListItem.icon) && this.iconPlaceholder == basicInvestmentListItem.iconPlaceholder && Intrinsics.areEqual(this.amountFormatted, basicInvestmentListItem.amountFormatted) && Intrinsics.areEqual(this.onClick, basicInvestmentListItem.onClick);
    }

    public int hashCode() {
        int hashCode = this.name.hashCode() * 31;
        String str = this.icon;
        return ((((((hashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.iconPlaceholder)) * 31) + this.amountFormatted.hashCode()) * 31) + this.onClick.hashCode();
    }

    public String toString() {
        return "BasicInvestmentListItem(name=" + this.name + ", icon=" + this.icon + ", iconPlaceholder=" + this.iconPlaceholder + ", amountFormatted=" + this.amountFormatted + ", onClick=" + this.onClick + ")";
    }

    public BasicInvestmentListItem(String name, String str, int i, String amountFormatted, Function0<Unit> onClick) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(amountFormatted, "amountFormatted");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        this.name = name;
        this.icon = str;
        this.iconPlaceholder = i;
        this.amountFormatted = amountFormatted;
        this.onClick = onClick;
    }

    public final String getAmountFormatted() {
        return this.amountFormatted;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final int getIconPlaceholder() {
        return this.iconPlaceholder;
    }

    public final String getName() {
        return this.name;
    }

    public final Function0<Unit> getOnClick() {
        return this.onClick;
    }
}
