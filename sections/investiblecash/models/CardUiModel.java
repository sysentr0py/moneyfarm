package com.moneyfarm.sections.investiblecash.models;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import io.sentry.protocol.Request;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CardUiModel.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012(\b\u0002\u0010\u0006\u001a\"\u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u0003\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t0\b\u0018\u00010\u0007\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J)\u0010\u001b\u001a\"\u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u0003\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t0\b\u0018\u00010\u0007HÆ\u0003J\t\u0010\u001c\u001a\u00020\rHÆ\u0003J[\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032(\b\u0002\u0010\u0006\u001a\"\u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u0003\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t0\b\u0018\u00010\u00072\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\r2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R1\u0010\u0006\u001a\"\u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u0003\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t0\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006$"}, d2 = {"Lcom/moneyfarm/sections/investiblecash/models/CardUiModel;", "Lcom/moneyfarm/sections/investiblecash/models/AbsInvestibleCashUiModel;", "type", "", "name", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "menuEntries", "", "Lkotlin/Pair;", "Lkotlin/Function1;", "Landroid/view/View;", "", "privateMode", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Z)V", "getType", "()Ljava/lang/String;", "getName", "getAmount", "getMenuEntries", "()Ljava/util/List;", "getPrivateMode", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "equals", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class CardUiModel extends AbsInvestibleCashUiModel {
    public static final int $stable = 8;
    private final String amount;
    private final List<Pair<String, Function1<View, Unit>>> menuEntries;
    private final String name;
    private final boolean privateMode;
    private final String type;

    public static /* synthetic */ CardUiModel copy$default(CardUiModel cardUiModel, String str, String str2, String str3, List list, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = cardUiModel.type;
        }
        if ((i & 2) != 0) {
            str2 = cardUiModel.name;
        }
        if ((i & 4) != 0) {
            str3 = cardUiModel.amount;
        }
        if ((i & 8) != 0) {
            list = cardUiModel.menuEntries;
        }
        if ((i & 16) != 0) {
            z = cardUiModel.privateMode;
        }
        boolean z2 = z;
        String str4 = str3;
        return cardUiModel.copy(str, str2, str4, list, z2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: component3, reason: from getter */
    public final String getAmount() {
        return this.amount;
    }

    public final List<Pair<String, Function1<View, Unit>>> component4() {
        return this.menuEntries;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getPrivateMode() {
        return this.privateMode;
    }

    public final CardUiModel copy(String type, String name, String amount, List<? extends Pair<String, ? extends Function1<? super View, Unit>>> menuEntries, boolean privateMode) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(amount, "amount");
        return new CardUiModel(type, name, amount, menuEntries, privateMode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CardUiModel)) {
            return false;
        }
        CardUiModel cardUiModel = (CardUiModel) other;
        return Intrinsics.areEqual(this.type, cardUiModel.type) && Intrinsics.areEqual(this.name, cardUiModel.name) && Intrinsics.areEqual(this.amount, cardUiModel.amount) && Intrinsics.areEqual(this.menuEntries, cardUiModel.menuEntries) && this.privateMode == cardUiModel.privateMode;
    }

    public int hashCode() {
        int hashCode = ((((this.type.hashCode() * 31) + this.name.hashCode()) * 31) + this.amount.hashCode()) * 31;
        List<Pair<String, Function1<View, Unit>>> list = this.menuEntries;
        return ((hashCode + (list == null ? 0 : list.hashCode())) * 31) + Boolean.hashCode(this.privateMode);
    }

    public String toString() {
        return "CardUiModel(type=" + this.type + ", name=" + this.name + ", amount=" + this.amount + ", menuEntries=" + this.menuEntries + ", privateMode=" + this.privateMode + ")";
    }

    public /* synthetic */ CardUiModel(String str, String str2, String str3, List list, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i & 8) != 0 ? null : list, z);
    }

    public final String getAmount() {
        return this.amount;
    }

    public final List<Pair<String, Function1<View, Unit>>> getMenuEntries() {
        return this.menuEntries;
    }

    public final String getName() {
        return this.name;
    }

    public final boolean getPrivateMode() {
        return this.privateMode;
    }

    public final String getType() {
        return this.type;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CardUiModel(String type, String name, String amount, List<? extends Pair<String, ? extends Function1<? super View, Unit>>> list, boolean z) {
        super(ViewHolderState.READY, null, 2, null);
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(amount, "amount");
        this.type = type;
        this.name = name;
        this.amount = amount;
        this.menuEntries = list;
        this.privateMode = z;
    }
}
