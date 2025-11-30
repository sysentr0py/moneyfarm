package com.moneyfarm.core.interactors.portfolio;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.IConstantsKt;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.data.publicApi.ModelPortfolioBreakdownEntity;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.tools.DevelopmentToolsKt;
import com.moneyfarm.tools.Flavor;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GetModelPortfolioBreakdownUseCase.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\"\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\u0006\u0010\n\u001a\u00020\u000bH\u0086B¢\u0006\u0002\u0010\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/core/interactors/portfolio/GetModelPortfolioBreakdownUseCase;", "", "datamanager", "Lcom/moneyfarm/core/Datamanager;", "<init>", "(Lcom/moneyfarm/core/Datamanager;)V", "invoke", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "Lcom/moneyfarm/data/publicApi/ModelPortfolioBreakdownEntity;", "modelPortfolioId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class GetModelPortfolioBreakdownUseCase {
    public static final int $stable;
    private static final String CDN_BASE_URL;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final Datamanager datamanager;

    public GetModelPortfolioBreakdownUseCase(Datamanager datamanager) {
        Intrinsics.checkNotNullParameter(datamanager, "datamanager");
        this.datamanager = datamanager;
    }

    /* compiled from: GetModelPortfolioBreakdownUseCase.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/moneyfarm/core/interactors/portfolio/GetModelPortfolioBreakdownUseCase$Companion;", "", "<init>", "()V", "CDN_BASE_URL", "", "getCDN_BASE_URL", "()Ljava/lang/String;", "environment", "getEnvironment", "url", "modelPortfolioId", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String getCDN_BASE_URL() {
            return GetModelPortfolioBreakdownUseCase.CDN_BASE_URL;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String getEnvironment() {
            return DevelopmentToolsKt.isFlavor(Flavor.PlayStore) ? "cdn" : "cdn-test";
        }

        public final String url(String modelPortfolioId) {
            Intrinsics.checkNotNullParameter(modelPortfolioId, "modelPortfolioId");
            return getCDN_BASE_URL() + "/model-portfolios/" + modelPortfolioId + "/breakdown.json";
        }
    }

    static {
        Companion companion = new Companion(null);
        INSTANCE = companion;
        $stable = 8;
        CDN_BASE_URL = IConstantsKt.HTTPS_SCHEMA + companion.getEnvironment() + ".moneyfarm.com/static";
    }

    public final Object invoke(String str, Continuation<? super Either<? extends MfErrorEntity, ModelPortfolioBreakdownEntity>> continuation) {
        return this.datamanager.getModelPortfolioBreakdown(INSTANCE.url(str), continuation);
    }
}
