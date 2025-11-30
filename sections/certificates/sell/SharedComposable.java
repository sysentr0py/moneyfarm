package com.moneyfarm.sections.certificates.sell;

import android.content.Context;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.res.PrimitiveResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.profileinstaller.ProfileVerifier;
import coil3.compose.SingletonAsyncImageKt;
import coil3.request.ImageRequest;
import coil3.request.ImageRequestsKt;
import com.moneyfarm.R;
import com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity;
import com.moneyfarm.ds.composables.ButtonSimpleKt;
import com.moneyfarm.ds.composables.ButtonSimpleStyle;
import com.moneyfarm.ds.composables.MarkdownViewKt;
import com.moneyfarm.ds.composables.SpacersKt;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.sections.instrument.trading.InstrumentUtilsKt;
import com.rudderstack.android.sdk.core.ReportManager;
import com.salesforce.marketingcloud.analytics.stats.b;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.ws.WebSocketProtocol;

/* compiled from: SharedComposable.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u001eB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JW\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\r2\u001e\b\u0002\u0010\u000e\u001a\u0018\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00050\u000f¢\u0006\u0002\b\u0011¢\u0006\u0002\b\u0012H\u0007¢\u0006\u0002\u0010\u0013J)\u0010\u0014\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\f\u001a\u00020\rH\u0007¢\u0006\u0002\u0010\u0018J9\u0010\u0019\u001a\u00020\u00052\b\u0010\u001a\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\rH\u0007¢\u0006\u0002\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/moneyfarm/sections/certificates/sell/SharedComposable;", "", "<init>", "()V", "AboutPage", "", "title", "", "markdown", "primaryCta", "Lcom/moneyfarm/sections/certificates/sell/SharedComposable$CallToActionUI;", "secondaryCta", "modifier", "Landroidx/compose/ui/Modifier;", "content", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/ColumnScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "(Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/sections/certificates/sell/SharedComposable$CallToActionUI;Lcom/moneyfarm/sections/certificates/sell/SharedComposable$CallToActionUI;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "AssetIcon", "url", "assetType", "Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;", "(Ljava/lang/String;Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "TradingHeader", "logoUrl", "name", "subTitle", "(Ljava/lang/String;Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "CallToActionUI", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class SharedComposable {
    public static final int $stable = 0;
    public static final SharedComposable INSTANCE = new SharedComposable();

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AboutPage$lambda$1(SharedComposable sharedComposable, String str, String str2, CallToActionUI callToActionUI, CallToActionUI callToActionUI2, Modifier modifier, Function3 function3, int i, int i2, Composer composer, int i3) {
        sharedComposable.AboutPage(str, str2, callToActionUI, callToActionUI2, modifier, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AssetIcon$lambda$2(SharedComposable sharedComposable, String str, AssetTypeEntity assetTypeEntity, Modifier modifier, int i, int i2, Composer composer, int i3) {
        sharedComposable.AssetIcon(str, assetTypeEntity, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TradingHeader$lambda$5(SharedComposable sharedComposable, String str, AssetTypeEntity assetTypeEntity, String str2, String str3, Modifier modifier, int i, int i2, Composer composer, int i3) {
        sharedComposable.TradingHeader(str, assetTypeEntity, str2, str3, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    private SharedComposable() {
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:67:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0090  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void AboutPage(final String title, final String markdown, final CallToActionUI primaryCta, final CallToActionUI secondaryCta, Modifier modifier, Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function3, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function32;
        final Modifier modifier3;
        final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function33;
        ScopeUpdateScope endRestartGroup;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(markdown, "markdown");
        Intrinsics.checkNotNullParameter(primaryCta, "primaryCta");
        Intrinsics.checkNotNullParameter(secondaryCta, "secondaryCta");
        Composer startRestartGroup = composer.startRestartGroup(-1662665532);
        ComposerKt.sourceInformation(startRestartGroup, "C(AboutPage)N(title,markdown,primaryCta,secondaryCta,modifier,content)39@1759L6,37@1676L1097:SharedComposable.kt#cylstz");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(title) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(markdown) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changedInstance(primaryCta) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= startRestartGroup.changedInstance(secondaryCta) ? 2048 : 1024;
        }
        int i5 = i2 & 16;
        if (i5 != 0) {
            i3 |= 24576;
        } else if ((i & 24576) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 16384 : 8192;
            i4 = i2 & 32;
            if (i4 == 0) {
                i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            } else if ((196608 & i) == 0) {
                function32 = function3;
                i3 |= startRestartGroup.changedInstance(function32) ? 131072 : 65536;
                if (!startRestartGroup.shouldExecute((74899 & i3) != 74898, i3 & 1)) {
                    startRestartGroup.skipToGroupEnd();
                    modifier3 = modifier2;
                    function33 = function32;
                } else {
                    Modifier modifier4 = i5 != 0 ? Modifier.INSTANCE : modifier2;
                    Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> m18454getLambda$264028057$app_playStoreRelease = i4 != 0 ? ComposableSingletons$SharedComposableKt.INSTANCE.m18454getLambda$264028057$app_playStoreRelease() : function32;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1662665532, i3, -1, "com.moneyfarm.sections.certificates.sell.SharedComposable.AboutPage (SharedComposable.kt:36)");
                    }
                    Modifier modifier5 = modifier4;
                    Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(BackgroundKt.m646backgroundbw27NRU$default(modifier4, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getSpace().getPrimary().m12618getRegular0d7_KjU(), null, 2, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, 0);
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                    Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, m1221padding3ABfNKs);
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
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -2010940214, "C44@1931L10,45@1985L6,42@1856L168,47@2037L33,48@2083L10,49@2106L9,50@2128L38,51@2179L278,58@2470L10,59@2493L270:SharedComposable.kt#cylstz");
                    int i6 = i3;
                    Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function34 = m18454getLambda$264028057$app_playStoreRelease;
                    TextKt.m2626Text4IGK_g(title, (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getH4(), startRestartGroup, i3 & 14, 0, 65530);
                    startRestartGroup = startRestartGroup;
                    MarkdownViewKt.m12080MarkdownViewG_u8Q3M(markdown, null, null, 0, 0, 0, 0, startRestartGroup, (i6 >> 3) & 14, WebSocketProtocol.PAYLOAD_SHORT);
                    SpacersKt.Spacer16(startRestartGroup, 0);
                    function34.invoke(columnScopeInstance, startRestartGroup, Integer.valueOf(((i6 >> 12) & b.p) | 6));
                    SpacerKt.Spacer(ColumnScope.weight$default(columnScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), startRestartGroup, 0);
                    Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(secondaryCta.getLabel(), fillMaxWidth$default, ButtonSimpleStyle.Secondary.INSTANCE, null, null, null, secondaryCta.getEnabled(), false, secondaryCta.getCallback(), startRestartGroup, (ButtonSimpleStyle.Secondary.$stable << 6) | 48, 184);
                    SpacersKt.Spacer16(startRestartGroup, 0);
                    Modifier fillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(primaryCta.getLabel(), fillMaxWidth$default2, ButtonSimpleStyle.Primary.INSTANCE, null, null, null, primaryCta.getEnabled(), false, primaryCta.getCallback(), startRestartGroup, (ButtonSimpleStyle.Primary.$stable << 6) | 48, 184);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    startRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function33 = function34;
                    modifier3 = modifier5;
                }
                endRestartGroup = startRestartGroup.endRestartGroup();
                if (endRestartGroup != null) {
                    endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.certificates.sell.SharedComposable$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit AboutPage$lambda$1;
                            AboutPage$lambda$1 = SharedComposable.AboutPage$lambda$1(SharedComposable.this, title, markdown, primaryCta, secondaryCta, modifier3, function33, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            return AboutPage$lambda$1;
                        }
                    });
                    return;
                }
                return;
            }
            function32 = function3;
            if (!startRestartGroup.shouldExecute((74899 & i3) != 74898, i3 & 1)) {
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        modifier2 = modifier;
        i4 = i2 & 32;
        if (i4 == 0) {
        }
        function32 = function3;
        if (!startRestartGroup.shouldExecute((74899 & i3) != 74898, i3 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:37:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void AssetIcon(final String str, final AssetTypeEntity assetType, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        Composer composer2;
        final Modifier modifier3;
        ScopeUpdateScope endRestartGroup;
        Intrinsics.checkNotNullParameter(assetType, "assetType");
        Composer startRestartGroup = composer.startRestartGroup(-1547149929);
        ComposerKt.sourceInformation(startRestartGroup, "C(AssetIcon)N(url,assetType,modifier)73@3038L7,77@3159L28,78@3209L28,82@3401L6,83@3462L52,85@3569L54,86@3668L6,87@3726L6,72@2972L819:SharedComposable.kt#cylstz");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(assetType.ordinal()) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 256 : 128;
            if (startRestartGroup.shouldExecute((i3 & 147) == 146, i3 & 1)) {
                composer2 = startRestartGroup;
                composer2.skipToGroupEnd();
                modifier3 = modifier2;
            } else {
                Modifier modifier4 = i4 != 0 ? Modifier.INSTANCE : modifier2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1547149929, i3, -1, "com.moneyfarm.sections.certificates.sell.SharedComposable.AssetIcon (SharedComposable.kt:70)");
                }
                int instrumentLogoPlaceholderRes = InstrumentUtilsKt.getInstrumentLogoPlaceholderRes(assetType);
                ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume = startRestartGroup.consume(localContext);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                Modifier modifier5 = modifier4;
                composer2 = startRestartGroup;
                SingletonAsyncImageKt.m9926AsyncImagex1rPTaM(ImageRequestsKt.crossfade(new ImageRequest.Builder((Context) consume).data(str), true).build(), null, BorderKt.m658borderxT4_qwU(SizeKt.m1273size3ABfNKs(BackgroundKt.m646backgroundbw27NRU$default(modifier4, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getAccent().getOnToken().getPrimary().m12375getRegular0d7_KjU(), null, 2, null), PrimitiveResources_androidKt.dimensionResource(R.dimen.instrument_logo_size, startRestartGroup, 0)), PrimitiveResources_androidKt.dimensionResource(R.dimen.instrument_logo_margin, startRestartGroup, 0), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getAccent().getOnToken().getPrimary().m12375getRegular0d7_KjU(), MoneyfarmTheme.INSTANCE.getShapes(startRestartGroup, MoneyfarmTheme.$stable).getMedium()), PainterResources_androidKt.painterResource(instrumentLogoPlaceholderRes, startRestartGroup, 0), PainterResources_androidKt.painterResource(instrumentLogoPlaceholderRes, startRestartGroup, 0), null, null, null, null, null, ContentScale.INSTANCE.getInside(), 0.0f, null, 0, false, composer2, 48, 6, 31712);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier5;
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.certificates.sell.SharedComposable$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit AssetIcon$lambda$2;
                        AssetIcon$lambda$2 = SharedComposable.AssetIcon$lambda$2(SharedComposable.this, str, assetType, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return AssetIcon$lambda$2;
                    }
                });
                return;
            }
            return;
        }
        modifier2 = modifier;
        if (startRestartGroup.shouldExecute((i3 & 147) == 146, i3 & 1)) {
        }
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:71:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0096  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void TradingHeader(final String str, final AssetTypeEntity assetType, final String name, final String subTitle, Modifier modifier, Composer composer, final int i, final int i2) {
        String str2;
        int i3;
        final Modifier modifier2;
        int i4;
        Composer composer2;
        ScopeUpdateScope endRestartGroup;
        Intrinsics.checkNotNullParameter(assetType, "assetType");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(subTitle, "subTitle");
        Composer startRestartGroup = composer.startRestartGroup(-1228058884);
        ComposerKt.sourceInformation(startRestartGroup, "C(TradingHeader)N(logoUrl,assetType,name,subTitle,modifier)94@3956L715:SharedComposable.kt#cylstz");
        if ((i & 6) == 0) {
            str2 = str;
            i3 = (startRestartGroup.changed(str2) ? 4 : 2) | i;
        } else {
            str2 = str;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(assetType.ordinal()) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changed(name) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= startRestartGroup.changed(subTitle) ? 2048 : 1024;
        }
        int i5 = i2 & 16;
        if (i5 != 0) {
            i3 |= 24576;
        } else if ((i & 24576) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 16384 : 8192;
            i4 = i3;
            if (startRestartGroup.shouldExecute((i4 & 9363) == 9362, i4 & 1)) {
                composer2 = startRestartGroup;
                composer2.skipToGroupEnd();
            } else {
                Modifier modifier3 = i5 != 0 ? Modifier.INSTANCE : modifier2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1228058884, i4, -1, "com.moneyfarm.sections.certificates.sell.SharedComposable.TradingHeader (SharedComposable.kt:93)");
                }
                Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(modifier3, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, startRestartGroup, 48);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, m1221padding3ABfNKs);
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
                Updater.m5404setimpl(m5397constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                    m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                    m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
                }
                Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2094639733, "C98@4103L93,102@4209L10,103@4232L429:SharedComposable.kt#cylstz");
                INSTANCE.AssetIcon(str2, assetType, null, startRestartGroup, (i4 & b.p) | (i4 & 14) | 3072, 4);
                SpacersKt.Spacer12(startRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Modifier.Companion companion = Modifier.INSTANCE;
                MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap2 = startRestartGroup.getCurrentCompositionLocalMap();
                Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(startRestartGroup, companion);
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
                Updater.m5404setimpl(m5397constructorimpl2, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5404setimpl(m5397constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m5397constructorimpl2.getInserting() || !Intrinsics.areEqual(m5397constructorimpl2.rememberedValue(), Integer.valueOf(hashCode2))) {
                    m5397constructorimpl2.updateRememberedValue(Integer.valueOf(hashCode2));
                    m5397constructorimpl2.apply(Integer.valueOf(hashCode2), setCompositeKeyHash2);
                }
                Updater.m5404setimpl(m5397constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1964348647, "C106@4339L10,107@4397L6,104@4257L183,111@4543L10,112@4604L6,109@4457L190:SharedComposable.kt#cylstz");
                composer2 = startRestartGroup;
                Modifier modifier4 = modifier3;
                TextKt.m2626Text4IGK_g(name, (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getLabel().m12666getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getH6(), composer2, (i4 >> 6) & 14, 0, 65530);
                TextKt.m2626Text4IGK_g(subTitle, (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(composer2, MoneyfarmTheme.$stable).getText().getLabel().m12666getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer2, MoneyfarmTheme.$stable).getBody1(), composer2, (i4 >> 9) & 14, 0, 65530);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier2 = modifier4;
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.certificates.sell.SharedComposable$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit TradingHeader$lambda$5;
                        TradingHeader$lambda$5 = SharedComposable.TradingHeader$lambda$5(SharedComposable.this, str, assetType, name, subTitle, modifier2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return TradingHeader$lambda$5;
                    }
                });
                return;
            }
            return;
        }
        modifier2 = modifier;
        i4 = i3;
        if (startRestartGroup.shouldExecute((i4 & 9363) == 9362, i4 & 1)) {
        }
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* compiled from: SharedComposable.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J7\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u00072\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u001f"}, d2 = {"Lcom/moneyfarm/sections/certificates/sell/SharedComposable$CallToActionUI;", "", "label", "", "style", "Lcom/moneyfarm/ds/composables/ButtonSimpleStyle;", ReportManager.METADATA_GZIP_KEY_IS_ENABLED, "", "callback", "Lkotlin/Function0;", "", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/ds/composables/ButtonSimpleStyle;ZLkotlin/jvm/functions/Function0;)V", "getLabel", "()Ljava/lang/String;", "getStyle", "()Lcom/moneyfarm/ds/composables/ButtonSimpleStyle;", "getEnabled", "()Z", "getCallback", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "component4", "copy", "equals", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class CallToActionUI {
        public static final int $stable = 8;
        private final Function0<Unit> callback;
        private final boolean enabled;
        private final String label;
        private final ButtonSimpleStyle style;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ CallToActionUI copy$default(CallToActionUI callToActionUI, String str, ButtonSimpleStyle buttonSimpleStyle, boolean z, Function0 function0, int i, Object obj) {
            if ((i & 1) != 0) {
                str = callToActionUI.label;
            }
            if ((i & 2) != 0) {
                buttonSimpleStyle = callToActionUI.style;
            }
            if ((i & 4) != 0) {
                z = callToActionUI.enabled;
            }
            if ((i & 8) != 0) {
                function0 = callToActionUI.callback;
            }
            return callToActionUI.copy(str, buttonSimpleStyle, z, function0);
        }

        /* renamed from: component1, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        /* renamed from: component2, reason: from getter */
        public final ButtonSimpleStyle getStyle() {
            return this.style;
        }

        /* renamed from: component3, reason: from getter */
        public final boolean getEnabled() {
            return this.enabled;
        }

        public final Function0<Unit> component4() {
            return this.callback;
        }

        public final CallToActionUI copy(String label, ButtonSimpleStyle style, boolean enabled, Function0<Unit> callback) {
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(style, "style");
            Intrinsics.checkNotNullParameter(callback, "callback");
            return new CallToActionUI(label, style, enabled, callback);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CallToActionUI)) {
                return false;
            }
            CallToActionUI callToActionUI = (CallToActionUI) other;
            return Intrinsics.areEqual(this.label, callToActionUI.label) && Intrinsics.areEqual(this.style, callToActionUI.style) && this.enabled == callToActionUI.enabled && Intrinsics.areEqual(this.callback, callToActionUI.callback);
        }

        public int hashCode() {
            return (((((this.label.hashCode() * 31) + this.style.hashCode()) * 31) + Boolean.hashCode(this.enabled)) * 31) + this.callback.hashCode();
        }

        public String toString() {
            return "CallToActionUI(label=" + this.label + ", style=" + this.style + ", enabled=" + this.enabled + ", callback=" + this.callback + ")";
        }

        public CallToActionUI(String label, ButtonSimpleStyle style, boolean z, Function0<Unit> callback) {
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(style, "style");
            Intrinsics.checkNotNullParameter(callback, "callback");
            this.label = label;
            this.style = style;
            this.enabled = z;
            this.callback = callback;
        }

        public final Function0<Unit> getCallback() {
            return this.callback;
        }

        public final boolean getEnabled() {
            return this.enabled;
        }

        public final String getLabel() {
            return this.label;
        }

        public final ButtonSimpleStyle getStyle() {
            return this.style;
        }
    }
}
