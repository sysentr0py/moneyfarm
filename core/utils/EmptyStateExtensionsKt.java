package com.moneyfarm.core.utils;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.profileinstaller.ProfileVerifier;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.ds.composables.EmptyStateData;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EmptyStateExtensions.kt */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u001aG\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0007¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"rememberError", "Lcom/moneyfarm/ds/composables/EmptyStateData$Error;", "Lcom/moneyfarm/ds/composables/EmptyStateData$Companion;", "style", "Lcom/moneyfarm/ds/composables/EmptyStateData$Style;", "title", "", "text", "ctaLabel", "ctaCallBack", "Lkotlin/Function0;", "", "(Lcom/moneyfarm/ds/composables/EmptyStateData$Companion;Lcom/moneyfarm/ds/composables/EmptyStateData$Style;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)Lcom/moneyfarm/ds/composables/EmptyStateData$Error;", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class EmptyStateExtensionsKt {
    public static final EmptyStateData.Error rememberError(EmptyStateData.Companion companion, EmptyStateData.Style style, String str, String str2, String str3, Function0<Unit> ctaCallBack, Composer composer, int i, int i2) {
        Intrinsics.checkNotNullParameter(companion, "<this>");
        Intrinsics.checkNotNullParameter(ctaCallBack, "ctaCallBack");
        ComposerKt.sourceInformationMarkerStart(composer, -543768486, "C(rememberError)N(style,title,text,ctaLabel,ctaCallBack)12@440L7,13@541L7,14@649L7,16@747L164:EmptyStateExtensions.kt#k0v95l");
        if ((i2 & 1) != 0) {
            style = EmptyStateData.Style.Default;
        }
        EmptyStateData.Style style2 = style;
        if ((i2 & 2) != 0) {
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = composer.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(composer);
            str = ((SmithersContext) consume).mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13922getGenericPlaceholderApiFailureTitleJxLJQgU(), new MfSParam[0]);
        }
        if ((i2 & 4) != 0) {
            ProvidableCompositionLocal<SmithersContext> localSmithers2 = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume2 = composer.consume(localSmithers2);
            ComposerKt.sourceInformationMarkerEnd(composer);
            str2 = ((SmithersContext) consume2).mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13920getGenericPlaceholderApiFailureMarkdownJxLJQgU(), new MfSParam[0]);
        }
        String str4 = str2;
        if ((i2 & 8) != 0) {
            ProvidableCompositionLocal<SmithersContext> localSmithers3 = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume3 = composer.consume(localSmithers3);
            ComposerKt.sourceInformationMarkerEnd(composer);
            str3 = ((SmithersContext) consume3).mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13919getGenericPlaceholderApiFailureCtaJxLJQgU(), new MfSParam[0]);
        }
        String str5 = str3;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-543768486, i, -1, "com.moneyfarm.core.utils.rememberError (EmptyStateExtensions.kt:16)");
        }
        ComposerKt.sourceInformationMarkerStart(composer, 1424509022, "CC(remember):EmptyStateExtensions.kt#9igjgp");
        boolean z = ((((i & 896) ^ 384) > 256 && composer.changed(str)) || (i & 384) == 256) | ((((i & 7168) ^ 3072) > 2048 && composer.changed(str4)) || (i & 3072) == 2048) | ((((57344 & i) ^ 24576) > 16384 && composer.changed(str5)) || (i & 24576) == 16384) | ((((458752 & i) ^ ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) > 131072 && composer.changed(ctaCallBack)) || (i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 131072);
        Object rememberedValue = composer.rememberedValue();
        if (z || rememberedValue == Composer.INSTANCE.getEmpty()) {
            EmptyStateData.Error error = new EmptyStateData.Error(style2, str, str4, str5, ctaCallBack);
            composer.updateRememberedValue(error);
            rememberedValue = error;
        }
        EmptyStateData.Error error2 = (EmptyStateData.Error) rememberedValue;
        ComposerKt.sourceInformationMarkerEnd(composer);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return error2;
    }
}
