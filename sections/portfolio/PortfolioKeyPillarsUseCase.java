package com.moneyfarm.sections.portfolio;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.domain.entities.portfolio.InvestmentStrategyEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioDefinition;
import com.moneyfarm.domain.entities.portfolio.PortfolioTypeEntity;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.portfolio.models.PortfolioPillarsUIModel;
import com.moneyfarm.ui.FeatureList;
import io.sentry.SentryBaseEvent;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioKeyPillarsUseCase.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0086\u0002¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/sections/portfolio/PortfolioKeyPillarsUseCase;", "", "<init>", "()V", "invoke", "Lcom/moneyfarm/sections/portfolio/models/PortfolioPillarsUIModel;", SentryBaseEvent.JsonKeys.USER, "Lcom/moneyfarm/domain/entities/user/UserEntity;", "portfolio", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioDefinition;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class PortfolioKeyPillarsUseCase {
    public static final int $stable = 0;
    private static final Companion Companion = new Companion(null);

    /* compiled from: PortfolioKeyPillarsUseCase.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[PortfolioTypeEntity.values().length];
            try {
                iArr[PortfolioTypeEntity.GIA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PortfolioTypeEntity.ISA.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[InvestmentStrategyEntity.values().length];
            try {
                iArr2[InvestmentStrategyEntity.AdviceAndExecution.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[InvestmentStrategyEntity.XO.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public final PortfolioPillarsUIModel invoke(UserEntity user, PortfolioDefinition portfolio) {
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(portfolio, "portfolio");
        int i = WhenMappings.$EnumSwitchMapping$1[portfolio.getInvestmentStrategy().ordinal()];
        if (i == 1) {
            if (WhenMappings.$EnumSwitchMapping$0[portfolio.getPortfolioType().ordinal()] == 1) {
                return Companion.getAdviceXPillars();
            }
            return null;
        }
        if (i != 2) {
            return null;
        }
        int i2 = WhenMappings.$EnumSwitchMapping$0[portfolio.getPortfolioType().ordinal()];
        if (i2 == 1) {
            return Companion.xoGiaPillars(user.getPlatform());
        }
        if (i2 != 2) {
            return null;
        }
        return Companion.xoIsaPillars(user.getPlatform());
    }

    /* compiled from: PortfolioKeyPillarsUseCase.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u000b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nR\u0011\u0010\u0004\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/portfolio/PortfolioKeyPillarsUseCase$Companion;", "", "<init>", "()V", "AdviceXPillars", "Lcom/moneyfarm/sections/portfolio/models/PortfolioPillarsUIModel;", "getAdviceXPillars", "()Lcom/moneyfarm/sections/portfolio/models/PortfolioPillarsUIModel;", "xoGiaPillars", "platform", "Lcom/moneyfarm/domain/entities/PlatformEntity;", "xoIsaPillars", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    private static final class Companion {

        /* compiled from: PortfolioKeyPillarsUseCase.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[PlatformEntity.values().length];
                try {
                    iArr[PlatformEntity.IT.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[PlatformEntity.GB.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final PortfolioPillarsUIModel getAdviceXPillars() {
            return new PortfolioPillarsUIModel(MfSSmithersKey.INSTANCE.m15793getPortfolioPillarsGiaAdviceAndExecutionSectionTitleJxLJQgU(), MfSSmithersKey.INSTANCE.m15792xc28dc5be(), CollectionsKt.listOf((Object[]) new FeatureList.Item[]{new FeatureList.Item(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15787getPortfolioPillarsGiaAdviceAndExecutionPillar1TitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15786x1851331c(), new MfSParam[0]), null, HugeIcons.INSTANCE.getIcon("discover-circle"), null, 20, null), new FeatureList.Item(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15789getPortfolioPillarsGiaAdviceAndExecutionPillar2TitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15788xfff3097b(), new MfSParam[0]), null, HugeIcons.INSTANCE.getIcon("search-01"), null, 20, null), new FeatureList.Item(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15791getPortfolioPillarsGiaAdviceAndExecutionPillar3TitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15790xe794dfda(), new MfSParam[0]), null, HugeIcons.INSTANCE.getIcon("champion"), null, 20, null)}), null);
        }

        public final PortfolioPillarsUIModel xoGiaPillars(PlatformEntity platform) {
            HugeIcons icon;
            HugeIcons icon2;
            Intrinsics.checkNotNullParameter(platform, "platform");
            String m15801getPortfolioPillarsGiaExecutionOnlySectionTitleJxLJQgU = MfSSmithersKey.INSTANCE.m15801getPortfolioPillarsGiaExecutionOnlySectionTitleJxLJQgU();
            String m15800getPortfolioPillarsGiaExecutionOnlySectionDescriptionJxLJQgU = MfSSmithersKey.INSTANCE.m15800getPortfolioPillarsGiaExecutionOnlySectionDescriptionJxLJQgU();
            FeatureList.Item[] itemArr = new FeatureList.Item[3];
            itemArr[0] = new FeatureList.Item(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15795getPortfolioPillarsGiaExecutionOnlyPillar1TitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15794getPortfolioPillarsGiaExecutionOnlyPillar1DescriptionJxLJQgU(), new MfSParam[0]), null, HugeIcons.INSTANCE.getIcon("discover-circle"), null, 20, null);
            String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15797getPortfolioPillarsGiaExecutionOnlyPillar2TitleJxLJQgU(), new MfSParam[0]);
            String m12700smithersCeaDx_A2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15796getPortfolioPillarsGiaExecutionOnlyPillar2DescriptionJxLJQgU(), new MfSParam[0]);
            int i = WhenMappings.$EnumSwitchMapping$0[platform.ordinal()];
            if (i == 1) {
                icon = HugeIcons.INSTANCE.getIcon("search-01");
            } else {
                if (i != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                icon = HugeIcons.INSTANCE.getIcon("layers-01");
            }
            itemArr[1] = new FeatureList.Item(m12700smithersCeaDx_A, m12700smithersCeaDx_A2, null, icon, null, 20, null);
            String m12700smithersCeaDx_A3 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15799getPortfolioPillarsGiaExecutionOnlyPillar3TitleJxLJQgU(), new MfSParam[0]);
            String m12700smithersCeaDx_A4 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15798getPortfolioPillarsGiaExecutionOnlyPillar3DescriptionJxLJQgU(), new MfSParam[0]);
            int i2 = WhenMappings.$EnumSwitchMapping$0[platform.ordinal()];
            if (i2 == 1) {
                icon2 = HugeIcons.INSTANCE.getIcon("champion");
            } else {
                if (i2 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                icon2 = HugeIcons.INSTANCE.getIcon("pie-chart");
            }
            itemArr[2] = new FeatureList.Item(m12700smithersCeaDx_A3, m12700smithersCeaDx_A4, null, icon2, null, 20, null);
            return new PortfolioPillarsUIModel(m15801getPortfolioPillarsGiaExecutionOnlySectionTitleJxLJQgU, m15800getPortfolioPillarsGiaExecutionOnlySectionDescriptionJxLJQgU, CollectionsKt.listOf((Object[]) itemArr), null);
        }

        public final PortfolioPillarsUIModel xoIsaPillars(PlatformEntity platform) {
            HugeIcons icon;
            HugeIcons icon2;
            Intrinsics.checkNotNullParameter(platform, "platform");
            String m15809getPortfolioPillarsIsaExecutionOnlySectionTitleJxLJQgU = MfSSmithersKey.INSTANCE.m15809getPortfolioPillarsIsaExecutionOnlySectionTitleJxLJQgU();
            String m15808getPortfolioPillarsIsaExecutionOnlySectionDescriptionJxLJQgU = MfSSmithersKey.INSTANCE.m15808getPortfolioPillarsIsaExecutionOnlySectionDescriptionJxLJQgU();
            FeatureList.Item[] itemArr = new FeatureList.Item[3];
            itemArr[0] = new FeatureList.Item(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15803getPortfolioPillarsIsaExecutionOnlyPillar1TitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15802getPortfolioPillarsIsaExecutionOnlyPillar1DescriptionJxLJQgU(), new MfSParam[0]), null, HugeIcons.INSTANCE.getIcon("discover-circle"), null, 20, null);
            String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15805getPortfolioPillarsIsaExecutionOnlyPillar2TitleJxLJQgU(), new MfSParam[0]);
            String m12700smithersCeaDx_A2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15804getPortfolioPillarsIsaExecutionOnlyPillar2DescriptionJxLJQgU(), new MfSParam[0]);
            int i = WhenMappings.$EnumSwitchMapping$0[platform.ordinal()];
            if (i == 1) {
                icon = HugeIcons.INSTANCE.getIcon("search-01");
            } else {
                if (i != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                icon = HugeIcons.INSTANCE.getIcon("layers-01");
            }
            itemArr[1] = new FeatureList.Item(m12700smithersCeaDx_A, m12700smithersCeaDx_A2, null, icon, null, 20, null);
            String m12700smithersCeaDx_A3 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15807getPortfolioPillarsIsaExecutionOnlyPillar3TitleJxLJQgU(), new MfSParam[0]);
            String m12700smithersCeaDx_A4 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15806getPortfolioPillarsIsaExecutionOnlyPillar3DescriptionJxLJQgU(), new MfSParam[0]);
            int i2 = WhenMappings.$EnumSwitchMapping$0[platform.ordinal()];
            if (i2 == 1) {
                icon2 = HugeIcons.INSTANCE.getIcon("champion");
            } else {
                if (i2 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                icon2 = HugeIcons.INSTANCE.getIcon("pie-chart");
            }
            itemArr[2] = new FeatureList.Item(m12700smithersCeaDx_A3, m12700smithersCeaDx_A4, null, icon2, null, 20, null);
            return new PortfolioPillarsUIModel(m15809getPortfolioPillarsIsaExecutionOnlySectionTitleJxLJQgU, m15808getPortfolioPillarsIsaExecutionOnlySectionDescriptionJxLJQgU, CollectionsKt.listOf((Object[]) itemArr), null);
        }
    }
}
