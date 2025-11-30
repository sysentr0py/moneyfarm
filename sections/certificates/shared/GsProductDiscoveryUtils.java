package com.moneyfarm.sections.certificates.shared;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.portfolioInstrument.DetailedInstrumentEntity;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.dashboard.shared.models.UiModelTag;
import com.moneyfarm.ui.TagView;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GsProductDiscoveryUtils.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b¨\u0006\t"}, d2 = {"Lcom/moneyfarm/sections/certificates/shared/GsProductDiscoveryUtils;", "", "<init>", "()V", "commonTags", "", "Lcom/moneyfarm/sections/dashboard/shared/models/UiModelTag;", "instrument", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class GsProductDiscoveryUtils {
    public static final int $stable = 0;
    public static final GsProductDiscoveryUtils INSTANCE = new GsProductDiscoveryUtils();

    /* compiled from: GsProductDiscoveryUtils.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DetailedInstrumentEntity.Complexity.values().length];
            try {
                iArr[DetailedInstrumentEntity.Complexity.COMPLEX.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DetailedInstrumentEntity.Complexity.SIMPLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private GsProductDiscoveryUtils() {
    }

    public final List<UiModelTag> commonTags(DetailedInstrumentEntity instrument) {
        Intrinsics.checkNotNullParameter(instrument, "instrument");
        int i = WhenMappings.$EnumSwitchMapping$0[instrument.getComplexityClassification().ordinal()];
        if (i == 1) {
            return CollectionsKt.listOf(new UiModelTag(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16761getProductSelectionGsCardInstrumentComplexTagJxLJQgU(), new MfSParam[0]), TagView.Style.Info.INSTANCE, null, null, 12, null));
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        return CollectionsKt.emptyList();
    }
}
