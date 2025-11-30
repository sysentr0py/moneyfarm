package com.moneyfarm.sections.transferisa.composables;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidImageBitmap_androidKt;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.firebase.Firebase;
import com.google.firebase.crashlytics.FirebaseCrashlyticsKt;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.domain.entities.user.UserSignatureEntity;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.composables.AlertKt;
import com.moneyfarm.ds.composables.AlertStyle;
import com.moneyfarm.ds.composables.ButtonSimpleBarKt;
import com.moneyfarm.ds.composables.ButtonSimpleBarOrientation;
import com.moneyfarm.ds.composables.ButtonSimpleKt;
import com.moneyfarm.ds.composables.ButtonSimpleStyle;
import com.moneyfarm.ds.composables.CardSimpleKt;
import com.moneyfarm.ds.composables.ErrorState;
import com.moneyfarm.ds.composables.MarkdownViewKt;
import com.moneyfarm.ds.composables.PreviewUtilsKt;
import com.moneyfarm.ds.composables.SignaturePadKt;
import com.moneyfarm.ds.composables.UniconKt;
import com.moneyfarm.ds.composables.models.CardBorder;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.sections.transferisa.composables.TransferIsaSignatureUiState;
import com.salesforce.android.smi.remote.internal.adapters.PolymorphicAdapterFactory;
import com.salesforce.marketingcloud.analytics.stats.b;
import io.sentry.protocol.App;
import io.sentry.rrweb.RRWebVideoEvent;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.io.encoding.Base64;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TransferIsaSignature.kt */
@Metadata(d1 = {"\u0000R\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\u001aU\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u000b\u001a\u00020\fH\u0007¢\u0006\u0002\u0010\r\u001a#\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u000f2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003¢\u0006\u0002\u0010\u0010\u001a7\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\b2\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\u0007H\u0003¢\u0006\u0002\u0010\u0014\u001a\u0015\u0010\u0015\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0016H\u0003¢\u0006\u0002\u0010\u0017\u001a\b\u0010\u0018\u001a\u00020\u0003H\u0007\u001a\r\u0010\u0019\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u001a\u001a\u0018\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\tH\u0007\u001a\b\u0010\u001e\u001a\u00020\u0003H\u0007\u001a\r\u0010\u001f\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u001a\u001a\r\u0010 \u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u001a\u001a\r\u0010!\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u001a\u001a\b\u0010\"\u001a\u00020\u0003H\u0007\u001a\r\u0010#\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u001a\u001a\b\u0010$\u001a\u00020\u0003H\u0007\u001a\r\u0010%\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u001a\u001a\b\u0010&\u001a\u00020\u0003H\u0007\u001a\r\u0010'\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u001a\u001a6\u0010(\u001a\u00020)2\b\b\u0002\u0010*\u001a\u00020\b2\b\b\u0002\u0010+\u001a\u00020\b2\b\b\u0002\u0010,\u001a\u00020\b2\u000e\b\u0002\u0010-\u001a\b\u0012\u0004\u0012\u00020\b0.H\u0002¨\u0006/²\u0006\n\u0010\u0013\u001a\u00020\bX\u008a\u008e\u0002"}, d2 = {"TransferIsaSignature", "", "state", "Lcom/moneyfarm/sections/transferisa/composables/TransferIsaSignatureUiState;", "onSign", "Lkotlin/Function0;", "onSignatureChanged", "Lkotlin/Function2;", "", "", "onContinue", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/moneyfarm/sections/transferisa/composables/TransferIsaSignatureUiState;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "NoSignature", "Lcom/moneyfarm/sections/transferisa/composables/TransferIsaSignatureUiState$InternalState$NoSignature;", "(Lcom/moneyfarm/sections/transferisa/composables/TransferIsaSignatureUiState$InternalState$NoSignature;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "AddSignature", "Lcom/moneyfarm/sections/transferisa/composables/TransferIsaSignatureUiState$InternalState$AddSignature;", "signatureKey", "(Lcom/moneyfarm/sections/transferisa/composables/TransferIsaSignatureUiState$InternalState$AddSignature;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "AlreadySigned", "Lcom/moneyfarm/sections/transferisa/composables/TransferIsaSignatureUiState$InternalState$AlreadySigned;", "(Lcom/moneyfarm/sections/transferisa/composables/TransferIsaSignatureUiState$InternalState$AlreadySigned;Landroidx/compose/runtime/Composer;I)V", "transferIsaNoSignatureContent", "TransferIsaNoSignaturePreview", "(Landroidx/compose/runtime/Composer;I)V", "transferIsaAddSignatureContent", "withClearCta", "withSignatureTooSmall", "transferIsaAddSignatureWithSignatureTooSmallContent", "TransferIsaAddSignatureWithSignatureTooSmallPreview", "TransferIsaAddSignatureWithClearCtaPreview", "TransferIsaAddSignatureWithoutClearCtaPreview", "transferIsaAddSignatureWithPostSignatureErrorContent", "TransferIsaAddSignatureWithPostSignatureErrorPreview", "transferIsaAlreadySignedContent", "TransferIsaAlreadySignedPreview", "transferIsaAlreadySignedWithPostTransferErrorContent", "TransferIsaAlreadySignedWithPostTransferErrorPreview", "mockUserSignatureEntity", "Lcom/moneyfarm/domain/entities/user/UserSignatureEntity;", "data", RRWebVideoEvent.JsonKeys.ENCODING, PolymorphicAdapterFactory.NETWORK_MIME_TYPE, App.JsonKeys.APP_PERMISSIONS, "", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class TransferIsaSignatureKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddSignature$lambda$18(TransferIsaSignatureUiState.InternalState.AddSignature addSignature, String str, Function2 function2, int i, Composer composer, int i2) {
        AddSignature(addSignature, str, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AlreadySigned$lambda$24(TransferIsaSignatureUiState.InternalState.AlreadySigned alreadySigned, int i, Composer composer, int i2) {
        AlreadySigned(alreadySigned, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NoSignature$lambda$13(TransferIsaSignatureUiState.InternalState.NoSignature noSignature, Function0 function0, int i, Composer composer, int i2) {
        NoSignature(noSignature, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferIsaAddSignatureWithClearCtaPreview$lambda$28(int i, Composer composer, int i2) {
        TransferIsaAddSignatureWithClearCtaPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferIsaAddSignatureWithPostSignatureErrorPreview$lambda$30(int i, Composer composer, int i2) {
        TransferIsaAddSignatureWithPostSignatureErrorPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferIsaAddSignatureWithSignatureTooSmallPreview$lambda$27(int i, Composer composer, int i2) {
        TransferIsaAddSignatureWithSignatureTooSmallPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferIsaAddSignatureWithoutClearCtaPreview$lambda$29(int i, Composer composer, int i2) {
        TransferIsaAddSignatureWithoutClearCtaPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferIsaAlreadySignedPreview$lambda$31(int i, Composer composer, int i2) {
        TransferIsaAlreadySignedPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferIsaAlreadySignedWithPostTransferErrorPreview$lambda$32(int i, Composer composer, int i2) {
        TransferIsaAlreadySignedWithPostTransferErrorPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferIsaNoSignaturePreview$lambda$25(int i, Composer composer, int i2) {
        TransferIsaNoSignaturePreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferIsaSignature$lambda$10(TransferIsaSignatureUiState transferIsaSignatureUiState, Function0 function0, Function2 function2, Function0 function02, Modifier modifier, int i, int i2, Composer composer, int i3) {
        TransferIsaSignature(transferIsaSignatureUiState, function0, function2, function02, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x04d0  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x04ac  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x04da  */
    /* JADX WARN: Removed duplicated region for block: B:81:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void TransferIsaSignature(TransferIsaSignatureUiState state, final Function0<Unit> onSign, final Function2<? super String, ? super Boolean, Unit> onSignatureChanged, final Function0<Unit> onContinue, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        final TransferIsaSignatureUiState transferIsaSignatureUiState;
        ScopeUpdateScope endRestartGroup;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(onSign, "onSign");
        Intrinsics.checkNotNullParameter(onSignatureChanged, "onSignatureChanged");
        Intrinsics.checkNotNullParameter(onContinue, "onContinue");
        Composer startRestartGroup = composer.startRestartGroup(1314209571);
        ComposerKt.sourceInformation(startRestartGroup, "C(TransferIsaSignature)N(state,onSign,onSignatureChanged,onContinue,modifier)88@3770L57,90@3833L3981:TransferIsaSignature.kt#m1fsll");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changedInstance(state) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changedInstance(onSign) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changedInstance(onSignatureChanged) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= startRestartGroup.changedInstance(onContinue) ? 2048 : 1024;
        }
        int i4 = i2 & 16;
        if (i4 != 0) {
            i3 |= 24576;
        } else if ((i & 24576) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 16384 : 8192;
            if (startRestartGroup.shouldExecute((i3 & 9363) == 9362, i3 & 1)) {
                transferIsaSignatureUiState = state;
                startRestartGroup.skipToGroupEnd();
            } else {
                Modifier.Companion companion = i4 != 0 ? Modifier.INSTANCE : modifier2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1314209571, i3, -1, "com.moneyfarm.sections.transferisa.composables.TransferIsaSignature (TransferIsaSignature.kt:87)");
                }
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 235019836, "CC(remember):TransferIsaSignature.kt#9igjgp");
                Object rememberedValue = startRestartGroup.rememberedValue();
                if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(UUID.randomUUID().toString(), null, 2, null);
                    startRestartGroup.updateRememberedValue(rememberedValue);
                }
                final MutableState mutableState = (MutableState) rememberedValue;
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, companion);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(startRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                startRestartGroup.startReusableNode();
                if (startRestartGroup.getInserting()) {
                    startRestartGroup.createNode(constructor);
                } else {
                    startRestartGroup.useNode();
                }
                Composer m5397constructorimpl = Updater.m5397constructorimpl(startRestartGroup);
                Updater.m5404setimpl(m5397constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                    m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                    m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
                }
                Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 767008629, "C95@4003L21,91@3871L2152:TransferIsaSignature.kt#m1fsll");
                Modifier verticalScroll$default = ScrollKt.verticalScroll$default(ColumnScope.weight$default(columnScopeInstance, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 1.0f, false, 2, null), ScrollKt.rememberScrollState(0, startRestartGroup, 0, 1), false, null, false, 14, null);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap2 = startRestartGroup.getCurrentCompositionLocalMap();
                Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(startRestartGroup, verticalScroll$default);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(startRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                startRestartGroup.startReusableNode();
                if (startRestartGroup.getInserting()) {
                    startRestartGroup.createNode(constructor2);
                } else {
                    startRestartGroup.useNode();
                }
                Composer m5397constructorimpl2 = Updater.m5397constructorimpl(startRestartGroup);
                Updater.m5404setimpl(m5397constructorimpl2, columnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5404setimpl(m5397constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m5397constructorimpl2.getInserting() || !Intrinsics.areEqual(m5397constructorimpl2.rememberedValue(), Integer.valueOf(hashCode2))) {
                    m5397constructorimpl2.updateRememberedValue(Integer.valueOf(hashCode2));
                    m5397constructorimpl2.apply(Integer.valueOf(hashCode2), setCompositeKeyHash2);
                }
                Updater.m5404setimpl(m5397constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -197254431, "C105@4382L6,106@4448L10,97@4050L425,117@4817L6,118@4883L10,109@4489L424,128@5432L282,135@5728L285:TransferIsaSignature.kt#m1fsll");
                Modifier modifier3 = companion;
                TextKt.m2626Text4IGK_g(state.getHeadingTitle(), PaddingKt.m1224paddingqDBjuR0(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12342getLD9Ej5fM(), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM()), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getH5(), startRestartGroup, 0, 0, 65528);
                TextKt.m2626Text4IGK_g(state.getHeadingSubtitle(), PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 2, null), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getBody1(), startRestartGroup, 0, 0, 65528);
                TransferIsaSignatureUiState.InternalState internalState = state.getInternalState();
                if (internalState instanceof TransferIsaSignatureUiState.InternalState.Idle) {
                    startRestartGroup.startReplaceGroup(270760859);
                    startRestartGroup.endReplaceGroup();
                } else if (internalState instanceof TransferIsaSignatureUiState.InternalState.NoSignature) {
                    startRestartGroup.startReplaceGroup(270763487);
                    ComposerKt.sourceInformation(startRestartGroup, "123@5106L40");
                    NoSignature((TransferIsaSignatureUiState.InternalState.NoSignature) state.getInternalState(), onSign, startRestartGroup, i3 & b.p);
                    startRestartGroup.endReplaceGroup();
                } else if (internalState instanceof TransferIsaSignatureUiState.InternalState.AddSignature) {
                    startRestartGroup.startReplaceGroup(270767290);
                    ComposerKt.sourceInformation(startRestartGroup, "124@5224L67");
                    AddSignature((TransferIsaSignatureUiState.InternalState.AddSignature) state.getInternalState(), TransferIsaSignature$lambda$1(mutableState), onSignatureChanged, startRestartGroup, i3 & 896);
                    startRestartGroup.endReplaceGroup();
                } else {
                    if (!(internalState instanceof TransferIsaSignatureUiState.InternalState.AlreadySigned)) {
                        startRestartGroup.startReplaceGroup(270758210);
                        startRestartGroup.endReplaceGroup();
                        throw new NoWhenBranchMatchedException();
                    }
                    startRestartGroup.startReplaceGroup(270771929);
                    ComposerKt.sourceInformation(startRestartGroup, "125@5370L34");
                    AlreadySigned((TransferIsaSignatureUiState.InternalState.AlreadySigned) state.getInternalState(), startRestartGroup, 0);
                    startRestartGroup.endReplaceGroup();
                }
                MarkdownViewKt.m12080MarkdownViewG_u8Q3M(state.getCaption(), PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM()), null, R.style.Body1, R.color.TextTitleRegular, 0, 0, startRestartGroup, 0, 100);
                AlertKt.Alert(state.getAlert().getTitle(), state.getAlert().getMessage(), PaddingKt.m1223paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null), state.getAlert().getStyle(), null, false, startRestartGroup, 0, 48);
                startRestartGroup = startRestartGroup;
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                startRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                TransferIsaSignatureUiState.InternalState internalState2 = state.getInternalState();
                if (internalState2 instanceof TransferIsaSignatureUiState.InternalState.Idle) {
                    startRestartGroup.startReplaceGroup(301905137);
                    startRestartGroup.endReplaceGroup();
                } else if (internalState2 instanceof TransferIsaSignatureUiState.InternalState.NoSignature) {
                    startRestartGroup.startReplaceGroup(301907633);
                    startRestartGroup.endReplaceGroup();
                } else {
                    if (internalState2 instanceof TransferIsaSignatureUiState.InternalState.AddSignature) {
                        startRestartGroup.startReplaceGroup(769313850);
                        ComposerKt.sourceInformation(startRestartGroup, "153@6407L946,151@6302L1051");
                        transferIsaSignatureUiState = state;
                        ButtonSimpleBarKt.ButtonSimpleBar(null, ButtonSimpleBarOrientation.Vertical, ComposableLambdaKt.rememberComposableLambda(-1895248917, true, new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaSignatureKt$$ExternalSyntheticLambda10
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                Unit TransferIsaSignature$lambda$9$lambda$7;
                                TransferIsaSignature$lambda$9$lambda$7 = TransferIsaSignatureKt.TransferIsaSignature$lambda$9$lambda$7(TransferIsaSignatureUiState.this, onContinue, onSignatureChanged, mutableState, (Composer) obj, ((Integer) obj2).intValue());
                                return TransferIsaSignature$lambda$9$lambda$7;
                            }
                        }, startRestartGroup, 54), startRestartGroup, 432, 1);
                        startRestartGroup.endReplaceGroup();
                    } else {
                        transferIsaSignatureUiState = state;
                        if (!(internalState2 instanceof TransferIsaSignatureUiState.InternalState.AlreadySigned)) {
                            startRestartGroup.startReplaceGroup(301903900);
                            startRestartGroup.endReplaceGroup();
                            throw new NoWhenBranchMatchedException();
                        }
                        startRestartGroup.startReplaceGroup(770441010);
                        ComposerKt.sourceInformation(startRestartGroup, "177@7477L307,177@7461L323");
                        ButtonSimpleBarKt.ButtonSimpleBar(null, null, ComposableLambdaKt.rememberComposableLambda(1841734316, true, new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaSignatureKt$$ExternalSyntheticLambda11
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                Unit TransferIsaSignature$lambda$9$lambda$8;
                                TransferIsaSignature$lambda$9$lambda$8 = TransferIsaSignatureKt.TransferIsaSignature$lambda$9$lambda$8(TransferIsaSignatureUiState.this, onContinue, (Composer) obj, ((Integer) obj2).intValue());
                                return TransferIsaSignature$lambda$9$lambda$8;
                            }
                        }, startRestartGroup, 54), startRestartGroup, 384, 3);
                        startRestartGroup.endReplaceGroup();
                    }
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    startRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier2 = modifier3;
                }
                transferIsaSignatureUiState = state;
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                startRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                }
                modifier2 = modifier3;
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup == null) {
                final TransferIsaSignatureUiState transferIsaSignatureUiState2 = transferIsaSignatureUiState;
                final Modifier modifier4 = modifier2;
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaSignatureKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit TransferIsaSignature$lambda$10;
                        TransferIsaSignature$lambda$10 = TransferIsaSignatureKt.TransferIsaSignature$lambda$10(TransferIsaSignatureUiState.this, onSign, onSignatureChanged, onContinue, modifier4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return TransferIsaSignature$lambda$10;
                    }
                });
                return;
            }
            return;
        }
        modifier2 = modifier;
        if (startRestartGroup.shouldExecute((i3 & 9363) == 9362, i3 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    private static final String TransferIsaSignature$lambda$1(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferIsaSignature$lambda$9$lambda$7(TransferIsaSignatureUiState transferIsaSignatureUiState, Function0 function0, final Function2 function2, final MutableState mutableState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C154@6429L349:TransferIsaSignature.kt#m1fsll");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1895248917, i, -1, "com.moneyfarm.sections.transferisa.composables.TransferIsaSignature.<anonymous>.<anonymous> (TransferIsaSignature.kt:154)");
            }
            ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(((TransferIsaSignatureUiState.InternalState.AddSignature) transferIsaSignatureUiState.getInternalState()).getCtaContinueLabel(), SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ButtonSimpleStyle.Primary.INSTANCE, null, null, null, ((TransferIsaSignatureUiState.InternalState.AddSignature) transferIsaSignatureUiState.getInternalState()).getCtaContinueEnabled(), false, function0, composer, (ButtonSimpleStyle.Primary.$stable << 6) | 48, 184);
            if (((TransferIsaSignatureUiState.InternalState.AddSignature) transferIsaSignatureUiState.getInternalState()).getCtaClearLabel() == null) {
                composer.startReplaceGroup(280026946);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(280026947);
                ComposerKt.sourceInformation(composer, "*167@7118L169,163@6865L448");
                Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                String ctaClearLabel = ((TransferIsaSignatureUiState.InternalState.AddSignature) transferIsaSignatureUiState.getInternalState()).getCtaClearLabel();
                ButtonSimpleStyle.Link link = ButtonSimpleStyle.Link.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer, 1464704182, "CC(remember):TransferIsaSignature.kt#9igjgp");
                boolean changed = composer.changed(function2);
                Object rememberedValue = composer.rememberedValue();
                if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaSignatureKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit TransferIsaSignature$lambda$9$lambda$7$lambda$6$lambda$5$lambda$4;
                            TransferIsaSignature$lambda$9$lambda$7$lambda$6$lambda$5$lambda$4 = TransferIsaSignatureKt.TransferIsaSignature$lambda$9$lambda$7$lambda$6$lambda$5$lambda$4(Function2.this, mutableState);
                            return TransferIsaSignature$lambda$9$lambda$7$lambda$6$lambda$5$lambda$4;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(ctaClearLabel, fillMaxWidth$default, link, null, null, null, false, false, (Function0) rememberedValue, composer, (ButtonSimpleStyle.Link.$stable << 6) | 48, 248);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferIsaSignature$lambda$9$lambda$7$lambda$6$lambda$5$lambda$4(Function2 function2, MutableState mutableState) {
        mutableState.setValue(UUID.randomUUID().toString());
        function2.invoke("", false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferIsaSignature$lambda$9$lambda$8(TransferIsaSignatureUiState transferIsaSignatureUiState, Function0 function0, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C178@7499L267:TransferIsaSignature.kt#m1fsll");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1841734316, i, -1, "com.moneyfarm.sections.transferisa.composables.TransferIsaSignature.<anonymous>.<anonymous> (TransferIsaSignature.kt:178)");
            }
            ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(((TransferIsaSignatureUiState.InternalState.AlreadySigned) transferIsaSignatureUiState.getInternalState()).getCtaLabel(), SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ButtonSimpleStyle.Primary.INSTANCE, null, null, null, false, false, function0, composer, (ButtonSimpleStyle.Primary.$stable << 6) | 48, 248);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private static final void NoSignature(final TransferIsaSignatureUiState.InternalState.NoSignature noSignature, final Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(-5059751);
        ComposerKt.sourceInformation(startRestartGroup, "C(NoSignature)N(state,onSign)197@8105L1376,192@7942L1539:TransferIsaSignature.kt#m1fsll");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(noSignature) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(function0) ? 32 : 16;
        }
        if (!startRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-5059751, i2, -1, "com.moneyfarm.sections.transferisa.composables.NoSignature (TransferIsaSignature.kt:191)");
            }
            CardSimpleKt.CardSimple(PaddingKt.m1223paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null), CardBorder.Default.INSTANCE, null, ComposableLambdaKt.rememberComposableLambda(-755146585, true, new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaSignatureKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit NoSignature$lambda$12;
                    NoSignature$lambda$12 = TransferIsaSignatureKt.NoSignature$lambda$12(TransferIsaSignatureUiState.InternalState.NoSignature.this, function0, (Composer) obj, ((Integer) obj2).intValue());
                    return NoSignature$lambda$12;
                }
            }, startRestartGroup, 54), startRestartGroup, 3120, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaSignatureKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit NoSignature$lambda$13;
                    NoSignature$lambda$13 = TransferIsaSignatureKt.NoSignature$lambda$13(TransferIsaSignatureUiState.InternalState.NoSignature.this, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                    return NoSignature$lambda$13;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NoSignature$lambda$12(TransferIsaSignatureUiState.InternalState.NoSignature noSignature, Function0 function0, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C198@8115L1360:TransferIsaSignature.kt#m1fsll");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-755146585, i, -1, "com.moneyfarm.sections.transferisa.composables.NoSignature.<anonymous> (TransferIsaSignature.kt:198)");
            }
            Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, m1221padding3ABfNKs);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor);
            } else {
                composer.useNode();
            }
            Composer m5397constructorimpl = Updater.m5397constructorimpl(composer);
            Updater.m5404setimpl(m5397constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 1739882118, "C205@8415L6,206@8500L6,202@8269L283,213@8762L6,214@8828L10,209@8566L289,221@9070L6,222@9138L10,217@8869L299,225@9182L283:TransferIsaSignature.kt#m1fsll");
            UniconKt.m12228UniconWithRoundBGlqbfp2Q(noSignature.getIcon(), null, null, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getInterface().getFeedback().getTip().m12566getLightest0d7_KjU(), 0.0f, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getInterface().getFeedback().getTip().m12568getStrong0d7_KjU(), false, 0, composer, 48, 212);
            Modifier m1225paddingqDBjuR0$default = PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 0.0f, 13, null);
            TextKt.m2626Text4IGK_g(noSignature.getTitle(), m1225paddingqDBjuR0$default, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getLabel().m12666getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m8697boximpl(TextAlign.INSTANCE.m8704getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getH5(), composer, 0, 0, 65016);
            Modifier m1225paddingqDBjuR0$default2 = PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM(), 0.0f, 0.0f, 13, null);
            TextKt.m2626Text4IGK_g(noSignature.getSubtitle(), m1225paddingqDBjuR0$default2, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getParagraph().m12677getLight0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m8697boximpl(TextAlign.INSTANCE.m8704getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getBody2(), composer, 0, 0, 65016);
            ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(noSignature.getCtaLabel(), PaddingKt.m1225paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dimens.Spacing.INSTANCE.m12342getLD9Ej5fM(), 0.0f, 0.0f, 13, null), ButtonSimpleStyle.Primary.INSTANCE, null, null, null, false, false, function0, composer, ButtonSimpleStyle.Primary.$stable << 6, 248);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private static final void AddSignature(final TransferIsaSignatureUiState.InternalState.AddSignature addSignature, final String str, final Function2<? super String, ? super Boolean, Unit> function2, Composer composer, final int i) {
        int i2;
        ErrorState.NoneCollapsed noneCollapsed;
        Composer startRestartGroup = composer.startRestartGroup(1689202060);
        ComposerKt.sourceInformation(startRestartGroup, "C(AddSignature)N(state,signatureKey,onSignatureChanged)239@9660L1327:TransferIsaSignature.kt#m1fsll");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(addSignature) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= startRestartGroup.changedInstance(function2) ? 256 : 128;
        }
        if (!startRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1689202060, i2, -1, "com.moneyfarm.sections.transferisa.composables.AddSignature (TransferIsaSignature.kt:238)");
            }
            Modifier m1223paddingVpY3zN4$default = PaddingKt.m1223paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, m1223paddingVpY3zN4$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(startRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            startRestartGroup.startReusableNode();
            if (startRestartGroup.getInserting()) {
                startRestartGroup.createNode(constructor);
            } else {
                startRestartGroup.useNode();
            }
            Composer m5397constructorimpl = Updater.m5397constructorimpl(startRestartGroup);
            Updater.m5404setimpl(m5397constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -876712964, "C251@10026L204,244@9792L438,256@10240L741:TransferIsaSignature.kt#m1fsll");
            if (addSignature.getSignatureTooSmall()) {
                noneCollapsed = ErrorState.ErrorUnderline.INSTANCE;
            } else {
                noneCollapsed = ErrorState.NoneCollapsed.INSTANCE;
            }
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1690842546, "CC(remember):TransferIsaSignature.kt#9igjgp");
            boolean z = (i2 & 896) == 256;
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (z || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaSignatureKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit AddSignature$lambda$17$lambda$15$lambda$14;
                        AddSignature$lambda$17$lambda$15$lambda$14 = TransferIsaSignatureKt.AddSignature$lambda$17$lambda$15$lambda$14(Function2.this, (String) obj, (Size) obj2);
                        return AddSignature$lambda$17$lambda$15$lambda$14;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            SignaturePadKt.SignaturePad(str, noneCollapsed, (Function2) rememberedValue, startRestartGroup, ((i2 >> 3) & 14) | (ErrorState.$stable << 3));
            Modifier m1225paddingqDBjuR0$default = PaddingKt.m1225paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM(), 0.0f, 0.0f, 13, null);
            Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM());
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m1080spacedBy0680j_4, centerVertically, startRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(startRestartGroup, m1225paddingqDBjuR0$default);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(startRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            startRestartGroup.startReusableNode();
            if (startRestartGroup.getInserting()) {
                startRestartGroup.createNode(constructor2);
            } else {
                startRestartGroup.useNode();
            }
            Composer m5397constructorimpl2 = Updater.m5397constructorimpl(startRestartGroup);
            Updater.m5404setimpl(m5397constructorimpl2, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl2.getInserting() || !Intrinsics.areEqual(m5397constructorimpl2.rememberedValue(), Integer.valueOf(hashCode2))) {
                m5397constructorimpl2.updateRememberedValue(Integer.valueOf(hashCode2));
                m5397constructorimpl2.apply(Integer.valueOf(hashCode2), setCompositeKeyHash2);
            }
            Updater.m5404setimpl(m5397constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 947836474, "C267@10726L6,263@10520L254,272@10875L6,273@10939L10,270@10788L183:TransferIsaSignature.kt#m1fsll");
            UniconKt.m12227UniconfWhpE4E(addSignature.getFooterIcon(), null, SizeKt.m1273size3ABfNKs(Modifier.INSTANCE, Dimens.IconSize.INSTANCE.m12336getUniconExtraSmallD9Ej5fM()), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getAccent().getBase().getPrimary().m12359getRegular0d7_KjU(), false, 0, startRestartGroup, 48, 48);
            TextKt.m2626Text4IGK_g(addSignature.getFooterLabel(), (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getTitle().m12687getLight0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getFooter1(), startRestartGroup, 0, 0, 65530);
            startRestartGroup = startRestartGroup;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaSignatureKt$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit AddSignature$lambda$18;
                    AddSignature$lambda$18 = TransferIsaSignatureKt.AddSignature$lambda$18(TransferIsaSignatureUiState.InternalState.AddSignature.this, str, function2, i, (Composer) obj, ((Integer) obj2).intValue());
                    return AddSignature$lambda$18;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddSignature$lambda$17$lambda$15$lambda$14(Function2 function2, String signatureBase64, Size size) {
        Intrinsics.checkNotNullParameter(signatureBase64, "signatureBase64");
        function2.invoke(signatureBase64, Boolean.valueOf(Float.intBitsToFloat((int) (size.m5908unboximpl() >> 32)) < 70.0f || Float.intBitsToFloat((int) (size.m5908unboximpl() & PreviewUtilsKt.PREVIEW_LIGHT_BG_COLOR)) < 30.0f));
        return Unit.INSTANCE;
    }

    private static final void AlreadySigned(final TransferIsaSignatureUiState.InternalState.AlreadySigned alreadySigned, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(237079275);
        ComposerKt.sourceInformation(startRestartGroup, "C(AlreadySigned)N(state)291@11438L1615:TransferIsaSignature.kt#m1fsll");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(alreadySigned) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(237079275, i2, -1, "com.moneyfarm.sections.transferisa.composables.AlreadySigned (TransferIsaSignature.kt:280)");
            }
            Modifier m1223paddingVpY3zN4$default = PaddingKt.m1223paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, m1223paddingVpY3zN4$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(startRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            startRestartGroup.startReusableNode();
            if (startRestartGroup.getInserting()) {
                startRestartGroup.createNode(constructor);
            } else {
                startRestartGroup.useNode();
            }
            Composer m5397constructorimpl = Updater.m5397constructorimpl(startRestartGroup);
            Updater.m5404setimpl(m5397constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -771098167, "C299@11680L616,296@11570L726,317@12306L741:TransferIsaSignature.kt#m1fsll");
            CardSimpleKt.CardSimple(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), CardBorder.Default.INSTANCE, null, ComposableLambdaKt.rememberComposableLambda(1034241155, true, new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaSignatureKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit AlreadySigned$lambda$23$lambda$21;
                    AlreadySigned$lambda$23$lambda$21 = TransferIsaSignatureKt.AlreadySigned$lambda$23$lambda$21(TransferIsaSignatureUiState.InternalState.AlreadySigned.this, (Composer) obj, ((Integer) obj2).intValue());
                    return AlreadySigned$lambda$23$lambda$21;
                }
            }, startRestartGroup, 54), startRestartGroup, 3126, 4);
            Modifier m1225paddingqDBjuR0$default = PaddingKt.m1225paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM(), 0.0f, 0.0f, 13, null);
            Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM());
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m1080spacedBy0680j_4, centerVertically, startRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(startRestartGroup, m1225paddingqDBjuR0$default);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(startRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            startRestartGroup.startReusableNode();
            if (startRestartGroup.getInserting()) {
                startRestartGroup.createNode(constructor2);
            } else {
                startRestartGroup.useNode();
            }
            Composer m5397constructorimpl2 = Updater.m5397constructorimpl(startRestartGroup);
            Updater.m5404setimpl(m5397constructorimpl2, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl2.getInserting() || !Intrinsics.areEqual(m5397constructorimpl2.rememberedValue(), Integer.valueOf(hashCode2))) {
                m5397constructorimpl2.updateRememberedValue(Integer.valueOf(hashCode2));
                m5397constructorimpl2.apply(Integer.valueOf(hashCode2), setCompositeKeyHash2);
            }
            Updater.m5404setimpl(m5397constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1779606639, "C328@12792L6,324@12586L254,333@12941L6,334@13005L10,331@12854L183:TransferIsaSignature.kt#m1fsll");
            UniconKt.m12227UniconfWhpE4E(alreadySigned.getFooterIcon(), null, SizeKt.m1273size3ABfNKs(Modifier.INSTANCE, Dimens.IconSize.INSTANCE.m12336getUniconExtraSmallD9Ej5fM()), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getAccent().getBase().getPrimary().m12359getRegular0d7_KjU(), false, 0, startRestartGroup, 48, 48);
            TextKt.m2626Text4IGK_g(alreadySigned.getFooterLabel(), (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getTitle().m12687getLight0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getFooter1(), startRestartGroup, 0, 0, 65530);
            startRestartGroup = startRestartGroup;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaSignatureKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit AlreadySigned$lambda$24;
                    AlreadySigned$lambda$24 = TransferIsaSignatureKt.AlreadySigned$lambda$24(TransferIsaSignatureUiState.InternalState.AlreadySigned.this, i, (Composer) obj, ((Integer) obj2).intValue());
                    return AlreadySigned$lambda$24;
                }
            });
        }
    }

    private static final Bitmap AlreadySigned$getBitmap(String str) {
        try {
            byte[] decode$default = Base64.decode$default(Base64.INSTANCE, str, 0, 0, 6, (Object) null);
            return BitmapFactory.decodeByteArray(decode$default, 0, decode$default.length);
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
            FirebaseCrashlyticsKt.getCrashlytics(Firebase.INSTANCE).recordException(e);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AlreadySigned$lambda$23$lambda$21(TransferIsaSignatureUiState.InternalState.AlreadySigned alreadySigned, Composer composer, int i) {
        Composer composer2;
        ComposerKt.sourceInformation(composer, "C300@11694L592:TransferIsaSignature.kt#m1fsll");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1034241155, i, -1, "com.moneyfarm.sections.transferisa.composables.AlreadySigned.<anonymous>.<anonymous> (TransferIsaSignature.kt:300)");
            }
            Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(SizeKt.m1259height3ABfNKs(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m8848constructorimpl(200)), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, m1221padding3ABfNKs);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor);
            } else {
                composer.useNode();
            }
            Composer m5397constructorimpl = Updater.m5397constructorimpl(composer);
            Updater.m5404setimpl(m5397constructorimpl, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1095244861, "C:TransferIsaSignature.kt#m1fsll");
            Bitmap AlreadySigned$getBitmap = AlreadySigned$getBitmap(alreadySigned.getSignature().getData());
            ImageBitmap asImageBitmap = AlreadySigned$getBitmap != null ? AndroidImageBitmap_androidKt.asImageBitmap(AlreadySigned$getBitmap) : null;
            if (asImageBitmap == null) {
                composer.startReplaceGroup(-1095195852);
                composer.endReplaceGroup();
                composer2 = composer;
            } else {
                composer.startReplaceGroup(-1095195851);
                ComposerKt.sourceInformation(composer, "*311@12206L6,307@11962L292");
                composer2 = composer;
                ImageKt.m712Image5hnEew(asImageBitmap, "", boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenter()), null, null, 0.0f, ColorFilter.Companion.m6145tintxETnrds$default(ColorFilter.INSTANCE, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0, 2, null), 0, composer2, 48, 184);
                composer2.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final TransferIsaSignatureUiState transferIsaNoSignatureContent() {
        return new TransferIsaSignatureUiState("Review and sign ISA Transfer form", "Please check the details before signing.", "By signing the box above, you authorise Moneyfarm to use your signature electronically or physically to collect the information on Isa Transfer form", new TransferIsaSignatureUiState.AlertData(null, "The transfer process typically takes 15-30 days depending on the provider. You will see the amount transferred directly in your portfolio. There are no costs for transferring an ISA.", AlertStyle.Info.INSTANCE), new TransferIsaSignatureUiState.InternalState.NoSignature(HugeIcons.INSTANCE.getIcon("signature"), "Add your signature", "Stored securely and used only with your authorisation", "Sign now"), false, false, 96, null);
    }

    public static final void TransferIsaNoSignaturePreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-122848700);
        ComposerKt.sourceInformation(startRestartGroup, "C(TransferIsaNoSignaturePreview)363@14176L266:TransferIsaSignature.kt#m1fsll");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-122848700, i, -1, "com.moneyfarm.sections.transferisa.composables.TransferIsaNoSignaturePreview (TransferIsaSignature.kt:362)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$TransferIsaSignatureKt.INSTANCE.m21022getLambda$1751072440$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaSignatureKt$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TransferIsaNoSignaturePreview$lambda$25;
                    TransferIsaNoSignaturePreview$lambda$25 = TransferIsaSignatureKt.TransferIsaNoSignaturePreview$lambda$25(i, (Composer) obj, ((Integer) obj2).intValue());
                    return TransferIsaNoSignaturePreview$lambda$25;
                }
            });
        }
    }

    public static final TransferIsaSignatureUiState transferIsaAddSignatureContent(boolean z, boolean z2) {
        return new TransferIsaSignatureUiState("Review and sign ISA Transfer form", "Please check the details before signing.", "By signing the box above, you authorise Moneyfarm to use your signature electronically or physically to collect the information on Isa Transfer form", new TransferIsaSignatureUiState.AlertData(null, "The transfer process typically takes 15-30 days depending on the provider. You will see the amount transferred directly in your portfolio. There are no costs for transferring an ISA.", AlertStyle.Info.INSTANCE), new TransferIsaSignatureUiState.InternalState.AddSignature("", z2, HugeIcons.INSTANCE.getIcon("square-lock-01"), "Stored securely and used only with your authorisation", "Sign and continue", true, z ? "Clear signature" : null), false, false, 96, null);
    }

    public static final TransferIsaSignatureUiState transferIsaAddSignatureWithSignatureTooSmallContent() {
        return new TransferIsaSignatureUiState("Review and sign ISA Transfer form", "Please check the details before signing.", "By signing the box above, you authorise Moneyfarm to use your signature electronically or physically to collect the information on Isa Transfer form", new TransferIsaSignatureUiState.AlertData("Invalid signature", "Your signature is too small, please draw it again.", AlertStyle.Warning.INSTANCE), new TransferIsaSignatureUiState.InternalState.AddSignature("", true, HugeIcons.INSTANCE.getIcon("square-lock-01"), "Stored securely and used only with your authorisation", "Sign and continue", false, "Clear signature"), false, false, 96, null);
    }

    public static final void TransferIsaAddSignatureWithSignatureTooSmallPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(2125331245);
        ComposerKt.sourceInformation(startRestartGroup, "C(TransferIsaAddSignatureWithSignatureTooSmallPreview)422@16801L288:TransferIsaSignature.kt#m1fsll");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2125331245, i, -1, "com.moneyfarm.sections.transferisa.composables.TransferIsaAddSignatureWithSignatureTooSmallPreview (TransferIsaSignature.kt:421)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$TransferIsaSignatureKt.INSTANCE.m21024getLambda$5740751$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaSignatureKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TransferIsaAddSignatureWithSignatureTooSmallPreview$lambda$27;
                    TransferIsaAddSignatureWithSignatureTooSmallPreview$lambda$27 = TransferIsaSignatureKt.TransferIsaAddSignatureWithSignatureTooSmallPreview$lambda$27(i, (Composer) obj, ((Integer) obj2).intValue());
                    return TransferIsaAddSignatureWithSignatureTooSmallPreview$lambda$27;
                }
            });
        }
    }

    public static final void TransferIsaAddSignatureWithClearCtaPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(975093503);
        ComposerKt.sourceInformation(startRestartGroup, "C(TransferIsaAddSignatureWithClearCtaPreview)438@17254L317:TransferIsaSignature.kt#m1fsll");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(975093503, i, -1, "com.moneyfarm.sections.transferisa.composables.TransferIsaAddSignatureWithClearCtaPreview (TransferIsaSignature.kt:437)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$TransferIsaSignatureKt.INSTANCE.m21027getLambda$932315525$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaSignatureKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TransferIsaAddSignatureWithClearCtaPreview$lambda$28;
                    TransferIsaAddSignatureWithClearCtaPreview$lambda$28 = TransferIsaSignatureKt.TransferIsaAddSignatureWithClearCtaPreview$lambda$28(i, (Composer) obj, ((Integer) obj2).intValue());
                    return TransferIsaAddSignatureWithClearCtaPreview$lambda$28;
                }
            });
        }
    }

    public static final void TransferIsaAddSignatureWithoutClearCtaPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(425435143);
        ComposerKt.sourceInformation(startRestartGroup, "C(TransferIsaAddSignatureWithoutClearCtaPreview)454@17739L318:TransferIsaSignature.kt#m1fsll");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(425435143, i, -1, "com.moneyfarm.sections.transferisa.composables.TransferIsaAddSignatureWithoutClearCtaPreview (TransferIsaSignature.kt:453)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$TransferIsaSignatureKt.INSTANCE.m21026getLambda$779591925$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaSignatureKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TransferIsaAddSignatureWithoutClearCtaPreview$lambda$29;
                    TransferIsaAddSignatureWithoutClearCtaPreview$lambda$29 = TransferIsaSignatureKt.TransferIsaAddSignatureWithoutClearCtaPreview$lambda$29(i, (Composer) obj, ((Integer) obj2).intValue());
                    return TransferIsaAddSignatureWithoutClearCtaPreview$lambda$29;
                }
            });
        }
    }

    public static final TransferIsaSignatureUiState transferIsaAddSignatureWithPostSignatureErrorContent() {
        return new TransferIsaSignatureUiState("Review and sign ISA Transfer form", "Please check the details before signing.", "By signing the box above, you authorise Moneyfarm to use your signature electronically or physically to collect the information on Isa Transfer form", new TransferIsaSignatureUiState.AlertData("Error with your signature", "Please try submitting your signature again. If the problem persists, feel free to contact us for support.", AlertStyle.Error.INSTANCE), new TransferIsaSignatureUiState.InternalState.AddSignature("", true, HugeIcons.INSTANCE.getIcon("square-lock-01"), "Stored securely and used only with your authorisation", "Sign and continue", true, "Clear signature"), false, false, 96, null);
    }

    public static final void TransferIsaAddSignatureWithPostSignatureErrorPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(154551154);
        ComposerKt.sourceInformation(startRestartGroup, "C(TransferIsaAddSignatureWithPostSignatureErrorPreview)491@19284L289:TransferIsaSignature.kt#m1fsll");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(154551154, i, -1, "com.moneyfarm.sections.transferisa.composables.TransferIsaAddSignatureWithPostSignatureErrorPreview (TransferIsaSignature.kt:490)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$TransferIsaSignatureKt.INSTANCE.m21020getLambda$1484171282$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaSignatureKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TransferIsaAddSignatureWithPostSignatureErrorPreview$lambda$30;
                    TransferIsaAddSignatureWithPostSignatureErrorPreview$lambda$30 = TransferIsaSignatureKt.TransferIsaAddSignatureWithPostSignatureErrorPreview$lambda$30(i, (Composer) obj, ((Integer) obj2).intValue());
                    return TransferIsaAddSignatureWithPostSignatureErrorPreview$lambda$30;
                }
            });
        }
    }

    public static final TransferIsaSignatureUiState transferIsaAlreadySignedContent() {
        return new TransferIsaSignatureUiState("Confirm your signature", "Review the ISA transfer form and submit your signature", "By signing the box above, you authorise Moneyfarm to use your signature electronically or physically to collect the information on Isa Transfer form", new TransferIsaSignatureUiState.AlertData(null, "The transfer process typically takes 15-30 days depending on the provider. You will see the amount transferred directly in your portfolio. There are no costs for transferring an ISA.", AlertStyle.Info.INSTANCE), new TransferIsaSignatureUiState.InternalState.AlreadySigned(mockUserSignatureEntity$default(null, null, null, null, 15, null), HugeIcons.INSTANCE.getIcon("square-lock-01"), "Stored securely and used only with your authorisation", "Confirm and continue"), false, false, 96, null);
    }

    public static final void TransferIsaAlreadySignedPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-219441593);
        ComposerKt.sourceInformation(startRestartGroup, "C(TransferIsaAlreadySignedPreview)526@20738L268:TransferIsaSignature.kt#m1fsll");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-219441593, i, -1, "com.moneyfarm.sections.transferisa.composables.TransferIsaAlreadySignedPreview (TransferIsaSignature.kt:525)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$TransferIsaSignatureKt.INSTANCE.m21021getLambda$1574359989$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaSignatureKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TransferIsaAlreadySignedPreview$lambda$31;
                    TransferIsaAlreadySignedPreview$lambda$31 = TransferIsaSignatureKt.TransferIsaAlreadySignedPreview$lambda$31(i, (Composer) obj, ((Integer) obj2).intValue());
                    return TransferIsaAlreadySignedPreview$lambda$31;
                }
            });
        }
    }

    public static final TransferIsaSignatureUiState transferIsaAlreadySignedWithPostTransferErrorContent() {
        return new TransferIsaSignatureUiState("Confirm your signature", "Review the ISA transfer form and submit your signature", "By signing the box above, you authorise Moneyfarm to use your signature electronically or physically to collect the information on Isa Transfer form", new TransferIsaSignatureUiState.AlertData("Transfer not completed", "We couldn’t process your request. If the issue continues, please reach out to our support team.", AlertStyle.Error.INSTANCE), new TransferIsaSignatureUiState.InternalState.AlreadySigned(mockUserSignatureEntity$default(null, null, null, null, 15, null), HugeIcons.INSTANCE.getIcon("square-lock-01"), "Stored securely and used only with your authorisation", "Confirm and continue"), false, false, 96, null);
    }

    public static final void TransferIsaAlreadySignedWithPostTransferErrorPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1443752260);
        ComposerKt.sourceInformation(startRestartGroup, "C(TransferIsaAlreadySignedWithPostTransferErrorPreview)560@22130L289:TransferIsaSignature.kt#m1fsll");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1443752260, i, -1, "com.moneyfarm.sections.transferisa.composables.TransferIsaAlreadySignedWithPostTransferErrorPreview (TransferIsaSignature.kt:559)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$TransferIsaSignatureKt.INSTANCE.getLambda$1212492600$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaSignatureKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TransferIsaAlreadySignedWithPostTransferErrorPreview$lambda$32;
                    TransferIsaAlreadySignedWithPostTransferErrorPreview$lambda$32 = TransferIsaSignatureKt.TransferIsaAlreadySignedWithPostTransferErrorPreview$lambda$32(i, (Composer) obj, ((Integer) obj2).intValue());
                    return TransferIsaAlreadySignedWithPostTransferErrorPreview$lambda$32;
                }
            });
        }
    }

    static /* synthetic */ UserSignatureEntity mockUserSignatureEntity$default(String str, String str2, String str3, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "signature data";
        }
        if ((i & 2) != 0) {
            str2 = UserSignatureEntity.INSTANCE.getEncoding(UserSignatureEntity.Encoding.Base64);
        }
        if ((i & 4) != 0) {
            str3 = UserSignatureEntity.INSTANCE.getMimeType(UserSignatureEntity.MimeType.ImagePng);
        }
        if ((i & 8) != 0) {
            list = UserSignatureEntity.INSTANCE.getPermissions(UserSignatureEntity.Permission.IsaTransfer, UserSignatureEntity.Permission.SippFct);
        }
        return mockUserSignatureEntity(str, str2, str3, list);
    }

    private static final UserSignatureEntity mockUserSignatureEntity(String str, String str2, String str3, List<String> list) {
        return new UserSignatureEntity(str, str2, str3, list);
    }
}
