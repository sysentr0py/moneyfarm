package com.moneyfarm.sections.portfolioanalytics.modelportfoliobreakdown;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.activity.compose.ComponentActivityKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.MfAbsPinActivity;
import com.moneyfarm.data.publicApi.ModelPortfolioBreakdownEntity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ModelPortfolioBreakdownActivity.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0014R\u0014\u0010\u0004\u001a\u00020\u0005X\u0094D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\r"}, d2 = {"Lcom/moneyfarm/sections/portfolioanalytics/modelportfoliobreakdown/ModelPortfolioBreakdownActivity;", "Lcom/moneyfarm/MfAbsPinActivity;", "<init>", "()V", "edgeToEdgeContent", "", "getEdgeToEdgeContent", "()Z", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ModelPortfolioBreakdownActivity extends MfAbsPinActivity {
    public static final String PARAM_BREAKDOWN = "PARAM_BREAKDOWN";
    public static final String PARAM_MODEL_PORTFOLIO_ID = "PARAM_MODEL_PORTFOLIO_ID";
    private final boolean edgeToEdgeContent = true;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Override // com.moneyfarm.MfAbsActivity
    protected boolean getEdgeToEdgeContent() {
        return this.edgeToEdgeContent;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.moneyfarm.MfAbsPinActivity, com.moneyfarm.MfAbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ComponentActivityKt.setContent$default(this, null, ComposableSingletons$ModelPortfolioBreakdownActivityKt.INSTANCE.m20434getLambda$1042308967$app_playStoreRelease(), 1, null);
    }

    /* compiled from: ModelPortfolioBreakdownActivity.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/sections/portfolioanalytics/modelportfoliobreakdown/ModelPortfolioBreakdownActivity$Companion;", "", "<init>", "()V", ModelPortfolioBreakdownActivity.PARAM_BREAKDOWN, "", ModelPortfolioBreakdownActivity.PARAM_MODEL_PORTFOLIO_ID, "launch", "", "context", "Landroid/content/Context;", "breakdown", "Lcom/moneyfarm/data/publicApi/ModelPortfolioBreakdownEntity;", "modelPortfolioId", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void launch(Context context, ModelPortfolioBreakdownEntity breakdown, String modelPortfolioId) {
            Intrinsics.checkNotNullParameter(breakdown, "breakdown");
            Intrinsics.checkNotNullParameter(modelPortfolioId, "modelPortfolioId");
            if (context != null) {
                context.startActivity(new Intent(context, (Class<?>) ModelPortfolioBreakdownActivity.class).putExtra(ModelPortfolioBreakdownActivity.PARAM_BREAKDOWN, breakdown).putExtra(ModelPortfolioBreakdownActivity.PARAM_MODEL_PORTFOLIO_ID, modelPortfolioId));
            }
        }
    }
}
