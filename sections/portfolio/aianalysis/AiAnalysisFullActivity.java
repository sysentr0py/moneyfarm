package com.moneyfarm.sections.portfolio.aianalysis;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import androidx.activity.compose.ComponentActivityKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.MfAbsActivity;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import java.io.Serializable;
import java.util.Date;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AiAnalysisFullActivity.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014¨\u0006\t"}, d2 = {"Lcom/moneyfarm/sections/portfolio/aianalysis/AiAnalysisFullActivity;", "Lcom/moneyfarm/MfAbsActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class AiAnalysisFullActivity extends MfAbsActivity {
    private static final String EXTRA_CONTENT = "extra_content";
    private static final String EXTRA_CREATED_AT = "extra_created_at";
    private static final String EXTRA_FORMATTED_DATE = "extra_formatted_date";
    private static final String EXTRA_PORTFOLIO_ID = "extra_portfolio_id";
    private static final String EXTRA_READING_TIME = "extra_reading_time";
    public static final int RESULT_REGENERATE = 1001;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: AiAnalysisFullActivity.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J6\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/sections/portfolio/aianalysis/AiAnalysisFullActivity$Companion;", "", "<init>", "()V", "EXTRA_CONTENT", "", "EXTRA_FORMATTED_DATE", "EXTRA_READING_TIME", "EXTRA_CREATED_AT", "EXTRA_PORTFOLIO_ID", "RESULT_REGENERATE", "", "launch", "", "context", "Landroid/content/Context;", "content", "formattedDate", "readingTimeMinutes", "createdAt", "Ljava/util/Date;", "portfolioId", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void launch(Context context, String content, String formattedDate, int readingTimeMinutes, Date createdAt, String portfolioId) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(content, "content");
            Intrinsics.checkNotNullParameter(formattedDate, "formattedDate");
            Intrinsics.checkNotNullParameter(createdAt, "createdAt");
            Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
            Intent intent = new Intent(context, (Class<?>) AiAnalysisFullActivity.class);
            intent.putExtra(AiAnalysisFullActivity.EXTRA_CONTENT, content);
            intent.putExtra(AiAnalysisFullActivity.EXTRA_FORMATTED_DATE, formattedDate);
            intent.putExtra(AiAnalysisFullActivity.EXTRA_READING_TIME, readingTimeMinutes);
            intent.putExtra(AiAnalysisFullActivity.EXTRA_CREATED_AT, createdAt);
            intent.putExtra(AiAnalysisFullActivity.EXTRA_PORTFOLIO_ID, portfolioId);
            context.startActivity(intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.moneyfarm.MfAbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        Object obj;
        super.onCreate(savedInstanceState);
        String stringExtra = getIntent().getStringExtra(EXTRA_CONTENT);
        final String str = stringExtra == null ? "" : stringExtra;
        String stringExtra2 = getIntent().getStringExtra(EXTRA_FORMATTED_DATE);
        final String str2 = stringExtra2 == null ? "" : stringExtra2;
        final int intExtra = getIntent().getIntExtra(EXTRA_READING_TIME, 1);
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        if (Build.VERSION.SDK_INT >= 33) {
            obj = intent.getSerializableExtra(EXTRA_CREATED_AT, Date.class);
        } else {
            Object serializableExtra = intent.getSerializableExtra(EXTRA_CREATED_AT);
            if (!(serializableExtra instanceof Date)) {
                serializableExtra = null;
            }
            obj = (Serializable) ((Date) serializableExtra);
        }
        final Date date = (Date) obj;
        String stringExtra3 = getIntent().getStringExtra(EXTRA_PORTFOLIO_ID);
        final String str3 = stringExtra3 == null ? "" : stringExtra3;
        ComponentActivityKt.setContent$default(this, null, ComposableLambdaKt.composableLambdaInstance(-1079224129, true, new Function2() { // from class: com.moneyfarm.sections.portfolio.aianalysis.AiAnalysisFullActivity$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj2, Object obj3) {
                Unit onCreate$lambda$4;
                onCreate$lambda$4 = AiAnalysisFullActivity.onCreate$lambda$4(str, str2, intExtra, date, str3, this, (Composer) obj2, ((Integer) obj3).intValue());
                return onCreate$lambda$4;
            }
        }), 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$4(final String str, final String str2, final int i, final Date date, final String str3, final AiAnalysisFullActivity aiAnalysisFullActivity, Composer composer, int i2) {
        ComposerKt.sourceInformation(composer, "C78@3551L559,78@3536L574:AiAnalysisFullActivity.kt#f1cwjp");
        if (!composer.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1079224129, i2, -1, "com.moneyfarm.sections.portfolio.aianalysis.AiAnalysisFullActivity.onCreate.<anonymous> (AiAnalysisFullActivity.kt:78)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-919122373, true, new Function2() { // from class: com.moneyfarm.sections.portfolio.aianalysis.AiAnalysisFullActivity$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onCreate$lambda$4$lambda$3;
                    onCreate$lambda$4$lambda$3 = AiAnalysisFullActivity.onCreate$lambda$4$lambda$3(str, str2, i, date, str3, aiAnalysisFullActivity, (Composer) obj, ((Integer) obj2).intValue());
                    return onCreate$lambda$4$lambda$3;
                }
            }, composer, 54), composer, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$4$lambda$3(final String str, final String str2, final int i, final Date date, final String str3, final AiAnalysisFullActivity aiAnalysisFullActivity, Composer composer, int i2) {
        ComposerKt.sourceInformation(composer, "C79@3585L511,79@3569L527:AiAnalysisFullActivity.kt#f1cwjp");
        if (!composer.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-919122373, i2, -1, "com.moneyfarm.sections.portfolio.aianalysis.AiAnalysisFullActivity.onCreate.<anonymous>.<anonymous> (AiAnalysisFullActivity.kt:79)");
            }
            SmithersContextKt.SmithersContext(null, ComposableLambdaKt.rememberComposableLambda(-1180914405, true, new Function2() { // from class: com.moneyfarm.sections.portfolio.aianalysis.AiAnalysisFullActivity$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onCreate$lambda$4$lambda$3$lambda$2;
                    onCreate$lambda$4$lambda$3$lambda$2 = AiAnalysisFullActivity.onCreate$lambda$4$lambda$3$lambda$2(str, str2, i, date, str3, aiAnalysisFullActivity, (Composer) obj, ((Integer) obj2).intValue());
                    return onCreate$lambda$4$lambda$3$lambda$2;
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$4$lambda$3$lambda$2(String str, String str2, int i, Date date, String str3, final AiAnalysisFullActivity aiAnalysisFullActivity, Composer composer, int i2) {
        ComposerKt.sourceInformation(composer, "C86@3935L121,80@3607L471:AiAnalysisFullActivity.kt#f1cwjp");
        if (!composer.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1180914405, i2, -1, "com.moneyfarm.sections.portfolio.aianalysis.AiAnalysisFullActivity.onCreate.<anonymous>.<anonymous>.<anonymous> (AiAnalysisFullActivity.kt:80)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, -987365740, "CC(remember):AiAnalysisFullActivity.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(aiAnalysisFullActivity);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.portfolio.aianalysis.AiAnalysisFullActivity$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit onCreate$lambda$4$lambda$3$lambda$2$lambda$1$lambda$0;
                        onCreate$lambda$4$lambda$3$lambda$2$lambda$1$lambda$0 = AiAnalysisFullActivity.onCreate$lambda$4$lambda$3$lambda$2$lambda$1$lambda$0(AiAnalysisFullActivity.this);
                        return onCreate$lambda$4$lambda$3$lambda$2$lambda$1$lambda$0;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            AiAnalysisFullActivityKt.AiAnalysisFullScreen(str, str2, i, date, str3, (Function0) rememberedValue, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$4$lambda$3$lambda$2$lambda$1$lambda$0(AiAnalysisFullActivity aiAnalysisFullActivity) {
        aiAnalysisFullActivity.setResult(1001);
        aiAnalysisFullActivity.finish();
        return Unit.INSTANCE;
    }
}
