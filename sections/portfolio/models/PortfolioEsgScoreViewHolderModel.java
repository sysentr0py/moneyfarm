package com.moneyfarm.sections.portfolio.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.portfolio.common.EsgScoreData;
import com.moneyfarm.sections.portfolio.models.AbsPortfolioViewHolderModel;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioEsgScoreViewHolderModel.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u00128\b\u0002\u0010\u0006\u001a2\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\u0007¢\u0006\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011RA\u0010\u0006\u001a2\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/portfolio/models/PortfolioEsgScoreViewHolderModel;", "Lcom/moneyfarm/sections/portfolio/models/AbsPortfolioViewHolderModel;", "state", "Lcom/moneyfarm/ui/viewholder/ViewHolderState;", "data", "Lcom/moneyfarm/sections/portfolio/common/EsgScoreData;", "showInfoBottomSheet", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "title", "markdown", "", "<init>", "(Lcom/moneyfarm/ui/viewholder/ViewHolderState;Lcom/moneyfarm/sections/portfolio/common/EsgScoreData;Lkotlin/jvm/functions/Function2;)V", "getData", "()Lcom/moneyfarm/sections/portfolio/common/EsgScoreData;", "getShowInfoBottomSheet", "()Lkotlin/jvm/functions/Function2;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class PortfolioEsgScoreViewHolderModel extends AbsPortfolioViewHolderModel {
    public static final int $stable = 8;
    private final EsgScoreData data;
    private final Function2<String, String, Unit> showInfoBottomSheet;

    public /* synthetic */ PortfolioEsgScoreViewHolderModel(ViewHolderState viewHolderState, EsgScoreData esgScoreData, Function2 function2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(viewHolderState, (i & 2) != 0 ? new EsgScoreData(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15641getPortfolioEsgRatingTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15640getPortfolioEsgRatingTextJxLJQgU(), new MfSParam[0]), "", MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15639getPortfolioEsgRatingFooterJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15638getPortfolioEsgRatingDisclaimerTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15637getPortfolioEsgRatingDisclaimerTextJxLJQgU(), new MfSParam[0])) : esgScoreData, (i & 4) != 0 ? new Function2() { // from class: com.moneyfarm.sections.portfolio.models.PortfolioEsgScoreViewHolderModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit _init_$lambda$0;
                _init_$lambda$0 = PortfolioEsgScoreViewHolderModel._init_$lambda$0((String) obj, (String) obj2);
                return _init_$lambda$0;
            }
        } : function2);
    }

    public final EsgScoreData getData() {
        return this.data;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(str2, "<unused var>");
        return Unit.INSTANCE;
    }

    public final Function2<String, String, Unit> getShowInfoBottomSheet() {
        return this.showInfoBottomSheet;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PortfolioEsgScoreViewHolderModel(ViewHolderState state, EsgScoreData data, Function2<? super String, ? super String, Unit> showInfoBottomSheet) {
        super(state, AbsPortfolioViewHolderModel.Weight.EsgScore, "portfolio-esg-score", PortfolioDetailCardType.EsgScore, null, null, null);
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(showInfoBottomSheet, "showInfoBottomSheet");
        this.data = data;
        this.showInfoBottomSheet = showInfoBottomSheet;
    }
}
