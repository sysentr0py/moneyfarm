package com.moneyfarm.sections.instrument.composable;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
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
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.domain.entities.portfolioInstrument.CorporateActionEntity;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.composables.ListItemKt;
import com.moneyfarm.ds.composables.SliceModifierKt;
import com.moneyfarm.ds.composables.UniconKt;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.salesforce.marketingcloud.analytics.stats.b;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CorporateActionsCalendar.kt */
@Metadata(d1 = {"\u0000V\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001f\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\fH\u0003¢\u0006\u0002\u0010\r\u001a9\u0010\u000e\u001a\u00020\b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\u00102\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\b0\u00122\b\b\u0002\u0010\u000b\u001a\u00020\fH\u0007¢\u0006\u0002\u0010\u0013\u001a\r\u0010\u0014\u001a\u00020\bH\u0007¢\u0006\u0002\u0010\u0015\u001a^\u0010\u0016\u001a\u00020\n2\b\b\u0002\u0010\u0017\u001a\u00020\u00022\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010\u001d\u001a\u00020\u00052\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010!2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0019H\u0002\"\u001a\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\"\u0018\u0010\u0000\u001a\u00020\u0001*\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0006¨\u0006#"}, d2 = {"smithersKey", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "Lcom/moneyfarm/domain/entities/portfolioInstrument/CorporateActionEntity$Event;", "getSmithersKey", "(Lcom/moneyfarm/domain/entities/portfolioInstrument/CorporateActionEntity$Event;)Ljava/lang/String;", "Lcom/moneyfarm/domain/entities/portfolioInstrument/CorporateActionEntity$Type;", "(Lcom/moneyfarm/domain/entities/portfolioInstrument/CorporateActionEntity$Type;)Ljava/lang/String;", "CorporateActionIcon", "", "item", "Lcom/moneyfarm/domain/entities/portfolioInstrument/CorporateActionEntity;", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/moneyfarm/domain/entities/portfolioInstrument/CorporateActionEntity;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "CorporateActionsCalendar", "items", "", "onItemSelect", "Lkotlin/Function1;", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "CorporateActionsCalendarPreview", "(Landroidx/compose/runtime/Composer;I)V", "mockCorporateActionEntity", "event", "id", "", "instrumentId", "status", "Lcom/moneyfarm/domain/entities/portfolioInstrument/CorporateActionEntity$Status;", "type", "decisionStatus", "Lcom/moneyfarm/domain/entities/portfolioInstrument/CorporateActionEntity$DecisionStatus;", "exDate", "Ljava/util/Date;", "narrativeFileUrl", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class CorporateActionsCalendarKt {

    /* compiled from: CorporateActionsCalendar.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[CorporateActionEntity.Event.Maturity.Type.values().length];
            try {
                iArr[CorporateActionEntity.Event.Maturity.Type.Early.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CorporateActionEntity.Event.Maturity.Type.Partial.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CorporateActionEntity.Event.Maturity.Type.Final.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[CorporateActionEntity.Event.Simple.Type.values().length];
            try {
                iArr2[CorporateActionEntity.Event.Simple.Type.CallOnIntermediateSecurity.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[CorporateActionEntity.Event.Simple.Type.Consent.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[CorporateActionEntity.Event.Simple.Type.Disclosure.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[CorporateActionEntity.Event.Simple.Type.DividendReinvestment.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[CorporateActionEntity.Event.Simple.Type.RepurchaseOffer.ordinal()] = 5;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[CorporateActionEntity.Event.Simple.Type.DividendOption.ordinal()] = 6;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[CorporateActionEntity.Event.Simple.Type.Conversion.ordinal()] = 7;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[CorporateActionEntity.Event.Simple.Type.Exchange.ordinal()] = 8;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[CorporateActionEntity.Event.Simple.Type.ExtraOrdinaryGeneralMeeting.ordinal()] = 9;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[CorporateActionEntity.Event.Simple.Type.WarrantExercise.ordinal()] = 10;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr2[CorporateActionEntity.Event.Simple.Type.AnnualGeneralMeeting.ordinal()] = 11;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr2[CorporateActionEntity.Event.Simple.Type.OrdinaryGeneralMeeting.ordinal()] = 12;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr2[CorporateActionEntity.Event.Simple.Type.TenderOffer.ordinal()] = 13;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr2[CorporateActionEntity.Event.Simple.Type.IntermediateSecurityDistribution.ordinal()] = 14;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr2[CorporateActionEntity.Event.Simple.Type.StockSplit.ordinal()] = 15;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr2[CorporateActionEntity.Event.Simple.Type.ReverseStockSplit.ordinal()] = 16;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr2[CorporateActionEntity.Event.Simple.Type.Merger.ordinal()] = 17;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr2[CorporateActionEntity.Event.Simple.Type.CapitalIncrease.ordinal()] = 18;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr2[CorporateActionEntity.Event.Simple.Type.Delisting.ordinal()] = 19;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr2[CorporateActionEntity.Event.Simple.Type.BonusIssue.ordinal()] = 20;
            } catch (NoSuchFieldError unused23) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[CorporateActionEntity.Type.values().length];
            try {
                iArr3[CorporateActionEntity.Type.Mandatory.ordinal()] = 1;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr3[CorporateActionEntity.Type.Voluntary.ordinal()] = 2;
            } catch (NoSuchFieldError unused25) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CorporateActionIcon$lambda$5(CorporateActionEntity corporateActionEntity, Modifier modifier, int i, int i2, Composer composer, int i3) {
        CorporateActionIcon(corporateActionEntity, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CorporateActionsCalendar$lambda$13(List list, Function1 function1, Modifier modifier, int i, int i2, Composer composer, int i3) {
        CorporateActionsCalendar(list, function1, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CorporateActionsCalendarPreview$lambda$14(int i, Composer composer, int i2) {
        CorporateActionsCalendarPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    private static final String getSmithersKey(CorporateActionEntity.Event event) {
        String m15161x65a20acb;
        if (event instanceof CorporateActionEntity.Event.Maturity) {
            int i = WhenMappings.$EnumSwitchMapping$0[((CorporateActionEntity.Event.Maturity) event).getType().ordinal()];
            if (i == 1) {
                m15161x65a20acb = MfSSmithersKey.INSTANCE.m15176x3bb60c39();
            } else if (i == 2) {
                m15161x65a20acb = MfSSmithersKey.INSTANCE.m15186x3143b5b();
            } else {
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                m15161x65a20acb = MfSSmithersKey.INSTANCE.m15182x6a1f7c06();
            }
        } else {
            if (!Intrinsics.areEqual(event, CorporateActionEntity.Event.Unknown.INSTANCE)) {
                if (!(event instanceof CorporateActionEntity.Event.Simple)) {
                    throw new NoWhenBranchMatchedException();
                }
                switch (WhenMappings.$EnumSwitchMapping$1[((CorporateActionEntity.Event.Simple) event).getType().ordinal()]) {
                    case 1:
                        m15161x65a20acb = MfSSmithersKey.INSTANCE.m15161x65a20acb();
                        break;
                    case 2:
                        m15161x65a20acb = MfSSmithersKey.INSTANCE.m15164xac8d4673();
                        break;
                    case 3:
                    case 9:
                    case 11:
                    case 12:
                    case 14:
                    case 15:
                    case 16:
                    case 17:
                    case 18:
                    case 19:
                    case 20:
                        break;
                    case 4:
                        m15161x65a20acb = MfSSmithersKey.INSTANCE.m15173x33a201ac();
                        break;
                    case 5:
                        m15161x65a20acb = MfSSmithersKey.INSTANCE.m15189xcdebb8c5();
                        break;
                    case 6:
                        m15161x65a20acb = MfSSmithersKey.INSTANCE.m15170x25c1e31d();
                        break;
                    case 7:
                        m15161x65a20acb = MfSSmithersKey.INSTANCE.m15167x4818fd8b();
                        break;
                    case 8:
                        m15161x65a20acb = MfSSmithersKey.INSTANCE.m15179x2c28e41e();
                        break;
                    case 10:
                        m15161x65a20acb = MfSSmithersKey.INSTANCE.m15196xffff0458();
                        break;
                    case 13:
                        m15161x65a20acb = MfSSmithersKey.INSTANCE.m15192x9de7ee65();
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
            }
            m15161x65a20acb = null;
        }
        return m15161x65a20acb == null ? MfSSmithersKey.INSTANCE.m15193xf473a843() : m15161x65a20acb;
    }

    private static final String getSmithersKey(CorporateActionEntity.Type type) {
        int i = WhenMappings.$EnumSwitchMapping$2[type.ordinal()];
        if (i == 1) {
            return MfSSmithersKey.INSTANCE.m15136xe23c6c8f();
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        return MfSSmithersKey.INSTANCE.m15139xcbc893a8();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void CorporateActionIcon(final CorporateActionEntity corporateActionEntity, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        final Modifier modifier2;
        Composer composer2;
        ScopeUpdateScope endRestartGroup;
        Date exDate;
        Modifier modifier3;
        Composer startRestartGroup = composer.startRestartGroup(513476508);
        ComposerKt.sourceInformation(startRestartGroup, "C(CorporateActionIcon)N(item,modifier):CorporateActionsCalendar.kt#rko8ef");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changedInstance(corporateActionEntity) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 32 : 16;
            if (startRestartGroup.shouldExecute((i3 & 19) == 18, i3 & 1)) {
                composer2 = startRestartGroup;
                composer2.skipToGroupEnd();
            } else {
                Modifier.Companion companion = i4 != 0 ? Modifier.INSTANCE : modifier2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(513476508, i3, -1, "com.moneyfarm.sections.instrument.composable.CorporateActionIcon (CorporateActionsCalendar.kt:84)");
                }
                CorporateActionEntity.Event event = corporateActionEntity.getEvent();
                if (event instanceof CorporateActionEntity.Event.Maturity) {
                    exDate = ((CorporateActionEntity.Event.Maturity) event).getPayDate();
                } else if (Intrinsics.areEqual(event, CorporateActionEntity.Event.Unknown.INSTANCE)) {
                    exDate = null;
                } else {
                    if (!(event instanceof CorporateActionEntity.Event.Simple)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    exDate = corporateActionEntity.getExDate();
                }
                if (exDate == null) {
                    startRestartGroup.startReplaceGroup(-1694457258);
                    ComposerKt.sourceInformation(startRestartGroup, "96@5584L6,97@5665L6,92@5393L320");
                    UniconKt.m12228UniconWithRoundBGlqbfp2Q(HugeIcons.INSTANCE.getIcon("calendar-03"), null, SizeKt.fillMaxSize$default(companion, 0.0f, 1, null), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getInterface().getFeedback().getTip().m12566getLightest0d7_KjU(), 0.0f, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getInterface().getFeedback().getTip().m12568getStrong0d7_KjU(), false, 0, startRestartGroup, HugeIcons.$stable | 48, 208);
                    startRestartGroup.endReplaceGroup();
                    modifier3 = companion;
                    composer2 = startRestartGroup;
                } else {
                    startRestartGroup.startReplaceGroup(-1694092419);
                    ComposerKt.sourceInformation(startRestartGroup, "100@5756L36,101@5820L34,102@5875L62,103@5956L58,108@6128L6,109@6201L6,105@6024L856");
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -470290272, "CC(remember):CorporateActionsCalendar.kt#9igjgp");
                    Object rememberedValue = startRestartGroup.rememberedValue();
                    if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                        rememberedValue = new SimpleDateFormat("MMM");
                        startRestartGroup.updateRememberedValue(rememberedValue);
                    }
                    SimpleDateFormat simpleDateFormat = (SimpleDateFormat) rememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -470288226, "CC(remember):CorporateActionsCalendar.kt#9igjgp");
                    Object rememberedValue2 = startRestartGroup.rememberedValue();
                    if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue2 = new SimpleDateFormat("d");
                        startRestartGroup.updateRememberedValue(rememberedValue2);
                    }
                    SimpleDateFormat simpleDateFormat2 = (SimpleDateFormat) rememberedValue2;
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -470286438, "CC(remember):CorporateActionsCalendar.kt#9igjgp");
                    boolean changed = startRestartGroup.changed(simpleDateFormat) | startRestartGroup.changed(exDate);
                    Object rememberedValue3 = startRestartGroup.rememberedValue();
                    if (changed || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue3 = simpleDateFormat.format(exDate);
                        startRestartGroup.updateRememberedValue(rememberedValue3);
                    }
                    String str = (String) rememberedValue3;
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -470283850, "CC(remember):CorporateActionsCalendar.kt#9igjgp");
                    boolean changed2 = startRestartGroup.changed(simpleDateFormat2) | startRestartGroup.changed(exDate);
                    Object rememberedValue4 = startRestartGroup.rememberedValue();
                    if (changed2 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue4 = simpleDateFormat2.format(exDate);
                        startRestartGroup.updateRememberedValue(rememberedValue4);
                    }
                    String str2 = (String) rememberedValue4;
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    Modifier fillMaxSize$default = SizeKt.fillMaxSize$default(BackgroundKt.m645backgroundbw27NRU(companion, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getSpace().getPrimary().m12618getRegular0d7_KjU(), MoneyfarmTheme.INSTANCE.getShapes(startRestartGroup, MoneyfarmTheme.$stable).getSmall()), 0.0f, 1, null);
                    Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
                    Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(center, centerHorizontally, startRestartGroup, 54);
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                    Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, fillMaxSize$default);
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
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1290556956, "C117@6473L6,115@6405L226,124@6710L6,122@6644L226:CorporateActionsCalendar.kt#rko8ef");
                    Intrinsics.checkNotNull(str);
                    composer2 = startRestartGroup;
                    modifier3 = companion;
                    TextKt.m2626Text4IGK_g(str, (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getLabel().m12665getPrimary0d7_KjU(), TextUnitKt.getSp(9), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(10), 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 199680, 6, 130002);
                    Intrinsics.checkNotNull(str2);
                    TextKt.m2626Text4IGK_g(str2, (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(composer2, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), TextUnitKt.getSp(13), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(14), 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 199680, 6, 130002);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endReplaceGroup();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier2 = modifier3;
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.composable.CorporateActionsCalendarKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit CorporateActionIcon$lambda$5;
                        CorporateActionIcon$lambda$5 = CorporateActionsCalendarKt.CorporateActionIcon$lambda$5(CorporateActionEntity.this, modifier2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return CorporateActionIcon$lambda$5;
                    }
                });
                return;
            }
            return;
        }
        modifier2 = modifier;
        if (startRestartGroup.shouldExecute((i3 & 19) == 18, i3 & 1)) {
        }
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:81:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0065  */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15, types: [int] */
    /* JADX WARN: Type inference failed for: r5v19 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void CorporateActionsCalendar(final List<CorporateActionEntity> items, final Function1<? super CorporateActionEntity, Unit> onItemSelect, Modifier modifier, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        Composer composer2;
        final Modifier modifier3;
        ScopeUpdateScope endRestartGroup;
        ?? r5;
        float m8848constructorimpl;
        float m8848constructorimpl2;
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(onItemSelect, "onItemSelect");
        Composer startRestartGroup = composer.startRestartGroup(-789479281);
        ComposerKt.sourceInformation(startRestartGroup, "C(CorporateActionsCalendar)N(items,onItemSelect,modifier)135@7047L1056:CorporateActionsCalendar.kt#rko8ef");
        int i3 = (i & 6) == 0 ? (startRestartGroup.changedInstance(items) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changedInstance(onItemSelect) ? 32 : 16;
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
                Modifier.Companion companion = i4 != 0 ? Modifier.INSTANCE : modifier2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-789479281, i3, -1, "com.moneyfarm.sections.instrument.composable.CorporateActionsCalendar (CorporateActionsCalendar.kt:135)");
                }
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
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1786939240, "C138@7110L7,142@7242L6,143@7300L10,140@7123L261:CorporateActionsCalendar.kt#rko8ef");
                ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume = startRestartGroup.consume(localSmithers);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                final SmithersContext smithersContext = (SmithersContext) consume;
                Modifier modifier4 = companion;
                boolean z = true;
                TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15210getPortfolioAssetsInstrumentEventsCalendarTitleJxLJQgU(), new MfSParam[0]), PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), 7, null), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getH6(), startRestartGroup, 0, 0, 65528);
                Composer composer3 = startRestartGroup;
                composer3.startReplaceGroup(1997315430);
                ComposerKt.sourceInformation(composer3, "*153@7592L31,155@7674L32,160@7913L22,161@7956L29,162@8013L44,152@7562L533");
                int i5 = 0;
                for (Object obj : items) {
                    int i6 = i5 + 1;
                    if (i5 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    final CorporateActionEntity corporateActionEntity = (CorporateActionEntity) obj;
                    boolean z2 = i5 == 0 ? z : false;
                    boolean z3 = i5 == CollectionsKt.getLastIndex(items) ? z : false;
                    final String smithersKey = getSmithersKey(corporateActionEntity.getEvent());
                    ComposableLambda rememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-2009928080, z, new Function2() { // from class: com.moneyfarm.sections.instrument.composable.CorporateActionsCalendarKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            Unit CorporateActionsCalendar$lambda$12$lambda$11$lambda$6;
                            CorporateActionsCalendar$lambda$12$lambda$11$lambda$6 = CorporateActionsCalendarKt.CorporateActionsCalendar$lambda$12$lambda$11$lambda$6(SmithersContext.this, smithersKey, (Composer) obj2, ((Integer) obj3).intValue());
                            return CorporateActionsCalendar$lambda$12$lambda$11$lambda$6;
                        }
                    }, composer3, 54);
                    Composer composer4 = composer3;
                    int i7 = i3;
                    Modifier m12157sliceBackground83Szm6w = SliceModifierKt.m12157sliceBackground83Szm6w(Modifier.INSTANCE, z2, z3, 0.0f, 0L, 0L, null, composer4, 6, 60);
                    composer3 = composer4;
                    if (z2) {
                        m8848constructorimpl = Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM();
                        r5 = 0;
                    } else {
                        r5 = 0;
                        m8848constructorimpl = Dp.m8848constructorimpl(0);
                    }
                    if (z3) {
                        m8848constructorimpl2 = Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM();
                    } else {
                        m8848constructorimpl2 = Dp.m8848constructorimpl((float) r5);
                    }
                    Modifier m1225paddingqDBjuR0$default = PaddingKt.m1225paddingqDBjuR0$default(m12157sliceBackground83Szm6w, 0.0f, m8848constructorimpl, 0.0f, m8848constructorimpl2, 5, null);
                    ComposerKt.sourceInformationMarkerStart(composer3, 737309796, "CC(remember):CorporateActionsCalendar.kt#9igjgp");
                    boolean changedInstance = composer3.changedInstance(corporateActionEntity) | ((i7 & b.p) == 32 ? true : r5);
                    Object rememberedValue = composer3.rememberedValue();
                    if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                        rememberedValue = new Function0() { // from class: com.moneyfarm.sections.instrument.composable.CorporateActionsCalendarKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit CorporateActionsCalendar$lambda$12$lambda$11$lambda$8$lambda$7;
                                CorporateActionsCalendar$lambda$12$lambda$11$lambda$8$lambda$7 = CorporateActionsCalendarKt.CorporateActionsCalendar$lambda$12$lambda$11$lambda$8$lambda$7(Function1.this, corporateActionEntity);
                                return CorporateActionsCalendar$lambda$12$lambda$11$lambda$8$lambda$7;
                            }
                        };
                        composer3.updateRememberedValue(rememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ListItemKt.ListItem(rememberComposableLambda, ClickableKt.m687clickableoSLSa3U$default(m1225paddingqDBjuR0$default, false, null, null, null, (Function0) rememberedValue, 15, null), ComposableLambdaKt.rememberComposableLambda(-417353481, true, new Function3() { // from class: com.moneyfarm.sections.instrument.composable.CorporateActionsCalendarKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj2, Object obj3, Object obj4) {
                            Unit CorporateActionsCalendar$lambda$12$lambda$11$lambda$9;
                            CorporateActionsCalendar$lambda$12$lambda$11$lambda$9 = CorporateActionsCalendarKt.CorporateActionsCalendar$lambda$12$lambda$11$lambda$9(CorporateActionEntity.this, (BoxScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                            return CorporateActionsCalendar$lambda$12$lambda$11$lambda$9;
                        }
                    }, composer3, 54), null, null, ComposableLambdaKt.rememberComposableLambda(-789479389, true, new Function3() { // from class: com.moneyfarm.sections.instrument.composable.CorporateActionsCalendarKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj2, Object obj3, Object obj4) {
                            Unit CorporateActionsCalendar$lambda$12$lambda$11$lambda$10;
                            CorporateActionsCalendar$lambda$12$lambda$11$lambda$10 = CorporateActionsCalendarKt.CorporateActionsCalendar$lambda$12$lambda$11$lambda$10(SmithersContext.this, corporateActionEntity, (RowScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                            return CorporateActionsCalendar$lambda$12$lambda$11$lambda$10;
                        }
                    }, composer3, 54), null, true, composer3, 12779910, 88);
                    i5 = i6;
                    i3 = i7;
                    z = true;
                }
                composer2 = composer3;
                composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier4;
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.composable.CorporateActionsCalendarKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        Unit CorporateActionsCalendar$lambda$13;
                        CorporateActionsCalendar$lambda$13 = CorporateActionsCalendarKt.CorporateActionsCalendar$lambda$13(items, onItemSelect, modifier3, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                        return CorporateActionsCalendar$lambda$13;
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CorporateActionsCalendar$lambda$12$lambda$11$lambda$6(SmithersContext smithersContext, String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C153@7594L27:CorporateActionsCalendar.kt#rko8ef");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2009928080, i, -1, "com.moneyfarm.sections.instrument.composable.CorporateActionsCalendar.<anonymous>.<anonymous>.<anonymous> (CorporateActionsCalendar.kt:153)");
            }
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(str, new MfSParam[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CorporateActionsCalendar$lambda$12$lambda$11$lambda$8$lambda$7(Function1 function1, CorporateActionEntity corporateActionEntity) {
        function1.invoke(corporateActionEntity);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CorporateActionsCalendar$lambda$12$lambda$11$lambda$9(CorporateActionEntity corporateActionEntity, BoxScope ListItem, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(ListItem, "$this$ListItem");
        ComposerKt.sourceInformation(composer, "C161@7958L25:CorporateActionsCalendar.kt#rko8ef");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-417353481, i, -1, "com.moneyfarm.sections.instrument.composable.CorporateActionsCalendar.<anonymous>.<anonymous>.<anonymous> (CorporateActionsCalendar.kt:161)");
            }
            CorporateActionIcon(corporateActionEntity, null, composer, 0, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CorporateActionsCalendar$lambda$12$lambda$11$lambda$10(SmithersContext smithersContext, CorporateActionEntity corporateActionEntity, RowScope ListItem, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(ListItem, "$this$ListItem");
        ComposerKt.sourceInformation(composer, "C162@8015L40:CorporateActionsCalendar.kt#rko8ef");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-789479389, i, -1, "com.moneyfarm.sections.instrument.composable.CorporateActionsCalendar.<anonymous>.<anonymous>.<anonymous> (CorporateActionsCalendar.kt:162)");
            }
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(getSmithersKey(corporateActionEntity.getType()), new MfSParam[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    public static final void CorporateActionsCalendarPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(735308703);
        ComposerKt.sourceInformation(startRestartGroup, "C(CorporateActionsCalendarPreview)172@8308L1978:CorporateActionsCalendar.kt#rko8ef");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(735308703, i, -1, "com.moneyfarm.sections.instrument.composable.CorporateActionsCalendarPreview (CorporateActionsCalendar.kt:172)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$CorporateActionsCalendarKt.INSTANCE.getLambda$33820835$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.composable.CorporateActionsCalendarKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit CorporateActionsCalendarPreview$lambda$14;
                    CorporateActionsCalendarPreview$lambda$14 = CorporateActionsCalendarKt.CorporateActionsCalendarPreview$lambda$14(i, (Composer) obj, ((Integer) obj2).intValue());
                    return CorporateActionsCalendarPreview$lambda$14;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ CorporateActionEntity mockCorporateActionEntity$default(CorporateActionEntity.Event event, String str, String str2, CorporateActionEntity.Status status, CorporateActionEntity.Type type, CorporateActionEntity.DecisionStatus decisionStatus, Date date, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            event = new CorporateActionEntity.Event.Maturity(new Date(), new Date(), CorporateActionEntity.Event.Maturity.Type.Early);
        }
        if ((i & 2) != 0) {
            str = "12345";
        }
        if ((i & 4) != 0) {
            str2 = "67890";
        }
        if ((i & 8) != 0) {
            status = CorporateActionEntity.Status.Upcoming;
        }
        if ((i & 16) != 0) {
            type = CorporateActionEntity.Type.Mandatory;
        }
        if ((i & 32) != 0) {
            decisionStatus = CorporateActionEntity.DecisionStatus.Approved;
        }
        if ((i & 64) != 0) {
            date = new Date();
        }
        if ((i & 128) != 0) {
            str3 = "https://example.com/narrative.pdf";
        }
        String str4 = str3;
        Date date2 = date;
        CorporateActionEntity.DecisionStatus decisionStatus2 = decisionStatus;
        CorporateActionEntity.Type type2 = type;
        CorporateActionEntity.Status status2 = status;
        String str5 = str2;
        return mockCorporateActionEntity(event, str, str5, status2, type2, decisionStatus2, date2, str4);
    }

    private static final CorporateActionEntity mockCorporateActionEntity(CorporateActionEntity.Event event, String str, String str2, CorporateActionEntity.Status status, CorporateActionEntity.Type type, CorporateActionEntity.DecisionStatus decisionStatus, Date date, String str3) {
        return new CorporateActionEntity(event, str, str2, status, type, decisionStatus, date, str3);
    }
}
