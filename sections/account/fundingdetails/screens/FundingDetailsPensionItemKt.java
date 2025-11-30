package com.moneyfarm.sections.account.fundingdetails.screens;

import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.BlurKt;
import androidx.compose.ui.draw.BlurredEdgeTreatment;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.profileinstaller.ProfileVerifier;
import com.moneyfarm.ds.composables.AlertCta;
import com.moneyfarm.ds.composables.AlertKt;
import com.moneyfarm.ds.composables.AlertStyle;
import com.moneyfarm.ds.composables.CardSimpleKt;
import com.moneyfarm.ds.composables.MfShimmerKt;
import com.moneyfarm.ds.composables.MfTag;
import com.moneyfarm.ds.composables.models.CardBorder;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import net.zetetic.database.sqlcipher.SQLiteDatabase;

/* compiled from: FundingDetailsPensionItem.kt */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u001ao\u0010\u0000\u001a\u00020\u00012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\fH\u0007¢\u0006\u0002\u0010\u0010\u001a\r\u0010\u0011\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u0012\u001a\r\u0010\u0013\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u0012\u001a\r\u0010\u0014\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u0012\u001a\r\u0010\u0015\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u0012\u001a\r\u0010\u0016\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u0012\u001a\r\u0010\u0017\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u0012¨\u0006\u0018"}, d2 = {"FundingDetailsPensionItem", "", "testTagId", "", "header", "tag", "Lcom/moneyfarm/sections/account/fundingdetails/screens/TagData;", "title", "subtitle", "description", "footer", "blurFooter", "", "alert", "Lcom/moneyfarm/sections/account/fundingdetails/screens/AlertData;", "makeItShimmer", "(Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/sections/account/fundingdetails/screens/TagData;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLcom/moneyfarm/sections/account/fundingdetails/screens/AlertData;ZLandroidx/compose/runtime/Composer;II)V", "FundingDetailsPensionItemPreview_FCT", "(Landroidx/compose/runtime/Composer;I)V", "FundingDetailsPensionItemPreview_FCT_with_Tag", "FundingDetailsPensionItemPreview_FCT_with_Tag_amount", "FundingDetailsPensionItemPreview_SIPP", "FundingDetailsPensionItemPreview_RecurringContribution", "FundingDetailsPensionItemPreview_Alert", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class FundingDetailsPensionItemKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsPensionItem$lambda$12(String str, String str2, TagData tagData, String str3, String str4, String str5, String str6, boolean z, AlertData alertData, boolean z2, int i, int i2, Composer composer, int i3) {
        FundingDetailsPensionItem(str, str2, tagData, str3, str4, str5, str6, z, alertData, z2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsPensionItemPreview_Alert$lambda$18(int i, Composer composer, int i2) {
        FundingDetailsPensionItemPreview_Alert(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsPensionItemPreview_FCT$lambda$13(int i, Composer composer, int i2) {
        FundingDetailsPensionItemPreview_FCT(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsPensionItemPreview_FCT_with_Tag$lambda$14(int i, Composer composer, int i2) {
        FundingDetailsPensionItemPreview_FCT_with_Tag(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsPensionItemPreview_FCT_with_Tag_amount$lambda$15(int i, Composer composer, int i2) {
        FundingDetailsPensionItemPreview_FCT_with_Tag_amount(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsPensionItemPreview_RecurringContribution$lambda$17(int i, Composer composer, int i2) {
        FundingDetailsPensionItemPreview_RecurringContribution(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsPensionItemPreview_SIPP$lambda$16(int i, Composer composer, int i2) {
        FundingDetailsPensionItemPreview_SIPP(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:82:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x00cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void FundingDetailsPensionItem(String str, final String header, final TagData tag, final String title, final String subtitle, String str2, String str3, boolean z, AlertData alertData, final boolean z2, Composer composer, final int i, final int i2) {
        String str4;
        int i3;
        int i4;
        String str5;
        int i5;
        int i6;
        int i7;
        Composer composer2;
        final String str6;
        final boolean z3;
        final AlertData alertData2;
        final String str7;
        ScopeUpdateScope endRestartGroup;
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Composer startRestartGroup = composer.startRestartGroup(-70157256);
        ComposerKt.sourceInformation(startRestartGroup, "C(FundingDetailsPensionItem)N(testTagId,header,tag,title,subtitle,description,footer,blurFooter,alert,makeItShimmer)48@1783L4068,43@1590L4261:FundingDetailsPensionItem.kt#13vzuu");
        int i8 = i2 & 1;
        if (i8 != 0) {
            i3 = i | 6;
            str4 = str;
        } else if ((i & 6) == 0) {
            str4 = str;
            i3 = (startRestartGroup.changed(str4) ? 4 : 2) | i;
        } else {
            str4 = str;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(header) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changedInstance(tag) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= startRestartGroup.changed(title) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= startRestartGroup.changed(subtitle) ? 16384 : 8192;
        }
        int i9 = i2 & 32;
        if (i9 != 0) {
            i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        } else if ((196608 & i) == 0) {
            i3 |= startRestartGroup.changed(str2) ? 131072 : 65536;
            i4 = i2 & 64;
            if (i4 == 0) {
                i3 |= 1572864;
            } else if ((1572864 & i) == 0) {
                str5 = str3;
                i3 |= startRestartGroup.changed(str5) ? 1048576 : 524288;
                i5 = i2 & 128;
                if (i5 != 0) {
                    i3 |= 12582912;
                } else if ((i & 12582912) == 0) {
                    i3 |= startRestartGroup.changed(z) ? 8388608 : 4194304;
                }
                i6 = i2 & 256;
                if (i6 != 0) {
                    i3 |= 100663296;
                } else if ((i & 100663296) == 0) {
                    i7 = i6;
                    i3 |= startRestartGroup.changed(alertData) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
                    if ((i & 805306368) == 0) {
                        i3 |= startRestartGroup.changed(z2) ? SQLiteDatabase.ENABLE_WRITE_AHEAD_LOGGING : SQLiteDatabase.CREATE_IF_NECESSARY;
                    }
                    if (startRestartGroup.shouldExecute((i3 & 306783379) == 306783378, i3 & 1)) {
                        composer2 = startRestartGroup;
                        composer2.skipToGroupEnd();
                        str6 = str2;
                        z3 = z;
                        alertData2 = alertData;
                        str7 = str4;
                    } else {
                        final String str8 = i8 != 0 ? null : str4;
                        final String str9 = i9 != 0 ? null : str2;
                        if (i4 != 0) {
                            str5 = null;
                        }
                        final boolean z4 = i5 != 0 ? false : z;
                        final AlertData alertData3 = i7 != 0 ? null : alertData;
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-70157256, i3, -1, "com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsPensionItem (FundingDetailsPensionItem.kt:42)");
                        }
                        Modifier m1222paddingVpY3zN4 = PaddingKt.m1222paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM());
                        CardBorder.Default r16 = CardBorder.Default.INSTANCE;
                        final String str10 = str5;
                        AlertData alertData4 = alertData3;
                        String str11 = str9;
                        ComposableLambda rememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1356708474, true, new Function2() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsPensionItemKt$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                Unit FundingDetailsPensionItem$lambda$11;
                                FundingDetailsPensionItem$lambda$11 = FundingDetailsPensionItemKt.FundingDetailsPensionItem$lambda$11(z2, alertData3, title, subtitle, str9, str10, header, tag, str8, z4, (Composer) obj, ((Integer) obj2).intValue());
                                return FundingDetailsPensionItem$lambda$11;
                            }
                        }, startRestartGroup, 54);
                        composer2 = startRestartGroup;
                        CardSimpleKt.CardSimple(m1222paddingVpY3zN4, r16, null, rememberComposableLambda, composer2, 3120, 4);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        str6 = str11;
                        str7 = str8;
                        z3 = z4;
                        alertData2 = alertData4;
                    }
                    final String str12 = str5;
                    endRestartGroup = composer2.endRestartGroup();
                    if (endRestartGroup == null) {
                        endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsPensionItemKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                Unit FundingDetailsPensionItem$lambda$12;
                                FundingDetailsPensionItem$lambda$12 = FundingDetailsPensionItemKt.FundingDetailsPensionItem$lambda$12(str7, header, tag, title, subtitle, str6, str12, z3, alertData2, z2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                                return FundingDetailsPensionItem$lambda$12;
                            }
                        });
                        return;
                    }
                    return;
                }
                i7 = i6;
                if ((i & 805306368) == 0) {
                }
                if (startRestartGroup.shouldExecute((i3 & 306783379) == 306783378, i3 & 1)) {
                }
                final String str122 = str5;
                endRestartGroup = composer2.endRestartGroup();
                if (endRestartGroup == null) {
                }
            }
            str5 = str3;
            i5 = i2 & 128;
            if (i5 != 0) {
            }
            i6 = i2 & 256;
            if (i6 != 0) {
            }
            i7 = i6;
            if ((i & 805306368) == 0) {
            }
            if (startRestartGroup.shouldExecute((i3 & 306783379) == 306783378, i3 & 1)) {
            }
            final String str1222 = str5;
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup == null) {
            }
        }
        i4 = i2 & 64;
        if (i4 == 0) {
        }
        str5 = str3;
        i5 = i2 & 128;
        if (i5 != 0) {
        }
        i6 = i2 & 256;
        if (i6 != 0) {
        }
        i7 = i6;
        if ((i & 805306368) == 0) {
        }
        if (startRestartGroup.shouldExecute((i3 & 306783379) == 306783378, i3 & 1)) {
        }
        final String str12222 = str5;
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsPensionItem$lambda$11(boolean z, final AlertData alertData, String str, String str2, String str3, String str4, String str5, final TagData tagData, String str6, boolean z2, Composer composer, int i) {
        Modifier.Companion companion;
        AlertCta.Link link;
        ComposerKt.sourceInformation(composer, "C49@1793L4052:FundingDetailsPensionItem.kt#13vzuu");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1356708474, i, -1, "com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsPensionItem.<anonymous> (FundingDetailsPensionItem.kt:49)");
            }
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, fillMaxWidth$default);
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
            ComposerKt.sourceInformationMarkerStart(composer, 858221129, "C53@1889L3287:FundingDetailsPensionItem.kt#13vzuu");
            Modifier fillMaxWidth$default2 = SizeKt.fillMaxWidth$default(PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM()), 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer, fillMaxWidth$default2);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor2);
            } else {
                composer.useNode();
            }
            Composer m5397constructorimpl2 = Updater.m5397constructorimpl(composer);
            Updater.m5404setimpl(m5397constructorimpl2, columnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl2.getInserting() || !Intrinsics.areEqual(m5397constructorimpl2.rememberedValue(), Integer.valueOf(hashCode2))) {
                m5397constructorimpl2.updateRememberedValue(Integer.valueOf(hashCode2));
                m5397constructorimpl2.apply(Integer.valueOf(hashCode2), setCompositeKeyHash2);
            }
            Updater.m5404setimpl(m5397constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 118175615, "C58@2048L1273,91@3505L58,92@3608L10,93@3666L6,87@3338L371,99@3893L58,100@3996L10,101@4058L6,95@3726L379:FundingDetailsPensionItem.kt#13vzuu");
            Modifier m1225paddingqDBjuR0$default = PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), 7, null);
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(composer, m1225paddingqDBjuR0$default);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor3);
            } else {
                composer.useNode();
            }
            Composer m5397constructorimpl3 = Updater.m5397constructorimpl(composer);
            Updater.m5404setimpl(m5397constructorimpl3, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl3.getInserting() || !Intrinsics.areEqual(m5397constructorimpl3.rememberedValue(), Integer.valueOf(hashCode3))) {
                m5397constructorimpl3.updateRememberedValue(Integer.valueOf(hashCode3));
                m5397constructorimpl3.apply(Integer.valueOf(hashCode3), setCompositeKeyHash3);
            }
            Updater.m5404setimpl(m5397constructorimpl3, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -146588769, "C64@2287L58,65@2394L10,66@2459L6,61@2169L339,68@2529L38,83@3240L63,69@2594L709:FundingDetailsPensionItem.kt#13vzuu");
            TextKt.m2626Text4IGK_g(str5, MfShimmerKt.m12098mfShimmerFAJjwEA(Modifier.INSTANCE, z, 0L, RectangleShapeKt.getRectangleShape(), 0L, null, null, composer, 3078, 58), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getParagraph().m12677getLight0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getBody2(), composer, 0, 0, 65528);
            SpacerKt.Spacer(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), composer, 0);
            MfTag mfTag = MfTag.INSTANCE;
            MfTag.Style style = tagData.getStyle();
            if (tagData.getOnClick() != null) {
                composer.startReplaceGroup(-146084338);
                ComposerKt.sourceInformation(composer, "73@2789L24");
                Modifier.Companion companion2 = Modifier.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer, -2082919922, "CC(remember):FundingDetailsPensionItem.kt#9igjgp");
                boolean changedInstance = composer.changedInstance(tagData);
                Object rememberedValue = composer.rememberedValue();
                if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsPensionItemKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit FundingDetailsPensionItem$lambda$11$lambda$10$lambda$6$lambda$3$lambda$1$lambda$0;
                            FundingDetailsPensionItem$lambda$11$lambda$10$lambda$6$lambda$3$lambda$1$lambda$0 = FundingDetailsPensionItemKt.FundingDetailsPensionItem$lambda$11$lambda$10$lambda$6$lambda$3$lambda$1$lambda$0(TagData.this);
                            return FundingDetailsPensionItem$lambda$11$lambda$10$lambda$6$lambda$3$lambda$1$lambda$0;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                companion = TestTagKt.testTag(ClickableKt.m687clickableoSLSa3U$default(companion2, false, null, null, null, (Function0) rememberedValue, 15, null), str6 == null ? "" : str6);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-145893812);
                composer.endReplaceGroup();
                companion = Modifier.INSTANCE;
            }
            mfTag.WithText(style, companion, tagData.getIcon() != null ? ComposableSingletons$FundingDetailsPensionItemKt.INSTANCE.getLambda$739292386$app_playStoreRelease() : null, ComposableLambdaKt.rememberComposableLambda(-1708120397, true, new Function2() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsPensionItemKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit FundingDetailsPensionItem$lambda$11$lambda$10$lambda$6$lambda$3$lambda$2;
                    FundingDetailsPensionItem$lambda$11$lambda$10$lambda$6$lambda$3$lambda$2 = FundingDetailsPensionItemKt.FundingDetailsPensionItem$lambda$11$lambda$10$lambda$6$lambda$3$lambda$2(TagData.this, (Composer) obj, ((Integer) obj2).intValue());
                    return FundingDetailsPensionItem$lambda$11$lambda$10$lambda$6$lambda$3$lambda$2;
                }
            }, composer, 54), composer, (MfTag.$stable << 12) | 3072, 0);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            int i2 = 0;
            TextKt.m2626Text4IGK_g(str, MfShimmerKt.m12098mfShimmerFAJjwEA(PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM(), 7, null), z, 0L, RectangleShapeKt.getRectangleShape(), 0L, null, null, composer, 3072, 58), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getH6(), composer, 0, 0, 65528);
            TextKt.m2626Text4IGK_g(str2, MfShimmerKt.m12098mfShimmerFAJjwEA(PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM(), 0.0f, 0.0f, 13, null), z, 0L, RectangleShapeKt.getRectangleShape(), 0L, null, null, composer, 3072, 58), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getParagraph().m12679getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getLabel2(), composer, 0, 0, 65528);
            Composer composer2 = composer;
            if (str3 == null) {
                composer2.startReplaceGroup(120163147);
                composer2.endReplaceGroup();
            } else {
                composer2.startReplaceGroup(120163148);
                ComposerKt.sourceInformation(composer2, "*108@4338L58,109@4445L10,110@4510L6,104@4161L400");
                TextKt.m2626Text4IGK_g(str3, MfShimmerKt.m12098mfShimmerFAJjwEA(PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM(), 0.0f, 0.0f, 13, null), z, 0L, RectangleShapeKt.getRectangleShape(), 0L, null, null, composer2, 3072, 58), MoneyfarmTheme.INSTANCE.getColors(composer2, MoneyfarmTheme.$stable).getText().getParagraph().m12679getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer2, MoneyfarmTheme.$stable).getBody1(), composer, 0, 0, 65528);
                composer2 = composer;
                Unit unit = Unit.INSTANCE;
                composer2.endReplaceGroup();
                Unit unit2 = Unit.INSTANCE;
            }
            if (str4 == null) {
                composer2.startReplaceGroup(120631929);
                composer2.endReplaceGroup();
            } else {
                composer2.startReplaceGroup(120631930);
                ComposerKt.sourceInformation(composer2, "*118@4807L58,120@5028L10,121@5093L6,114@4630L514");
                Modifier m12098mfShimmerFAJjwEA = MfShimmerKt.m12098mfShimmerFAJjwEA(PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM(), 0.0f, 0.0f, 13, null), z, 0L, RectangleShapeKt.getRectangleShape(), 0L, null, null, composer2, 3072, 58);
                if (z2) {
                    i2 = 8;
                }
                TextKt.m2626Text4IGK_g(str4, BlurKt.m5605blurF8QBwvs(m12098mfShimmerFAJjwEA, Dp.m8848constructorimpl(i2), BlurredEdgeTreatment.INSTANCE.m5615getUnboundedGoahg()), MoneyfarmTheme.INSTANCE.getColors(composer2, MoneyfarmTheme.$stable).getText().getParagraph().m12679getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer2, MoneyfarmTheme.$stable).getBody1(), composer, 0, 0, 65528);
                composer2 = composer;
                Unit unit3 = Unit.INSTANCE;
                composer2.endReplaceGroup();
                Unit unit4 = Unit.INSTANCE;
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (!z) {
                composer2.startReplaceGroup(1690355458);
                ComposerKt.sourceInformation(composer2, "");
                if (alertData == null) {
                    composer2.startReplaceGroup(861435238);
                    composer2.endReplaceGroup();
                } else {
                    composer2.startReplaceGroup(861435239);
                    ComposerKt.sourceInformation(composer2, "*127@5260L543");
                    String message = alertData.getMessage();
                    Modifier testTag = TestTagKt.testTag(Modifier.INSTANCE, str6 == null ? "" : str6);
                    AlertStyle.Info info = AlertStyle.Info.INSTANCE;
                    if (alertData.getCta() != null) {
                        composer2.startReplaceGroup(530397937);
                        ComposerKt.sourceInformation(composer2, "133@5603L86");
                        String cta = alertData.getCta();
                        String str7 = str6 + "_alert";
                        ComposerKt.sourceInformationMarkerStart(composer2, -1922550678, "CC(remember):FundingDetailsPensionItem.kt#9igjgp");
                        boolean changed = composer2.changed(alertData);
                        Object rememberedValue2 = composer2.rememberedValue();
                        if (changed || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsPensionItemKt$$ExternalSyntheticLambda4
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    Unit FundingDetailsPensionItem$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7;
                                    FundingDetailsPensionItem$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7 = FundingDetailsPensionItemKt.FundingDetailsPensionItem$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7(AlertData.this);
                                    return FundingDetailsPensionItem$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7;
                                }
                            };
                            composer2.updateRememberedValue(rememberedValue2);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        link = new AlertCta.Link(cta, str7, (Function0) rememberedValue2);
                        composer2.endReplaceGroup();
                    } else {
                        composer2.startReplaceGroup(530587378);
                        composer2.endReplaceGroup();
                        link = null;
                    }
                    AlertKt.Alert(null, message, testTag, info, link, false, composer2, (AlertStyle.Info.$stable << 9) | 6, 32);
                    Unit unit5 = Unit.INSTANCE;
                    composer2.endReplaceGroup();
                    Unit unit6 = Unit.INSTANCE;
                }
            } else {
                composer2.startReplaceGroup(856223922);
            }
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
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsPensionItem$lambda$11$lambda$10$lambda$6$lambda$3$lambda$1$lambda$0(TagData tagData) {
        tagData.getOnClick().invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsPensionItem$lambda$11$lambda$10$lambda$6$lambda$3$lambda$2(TagData tagData, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C84@3266L15:FundingDetailsPensionItem.kt#13vzuu");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1708120397, i, -1, "com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsPensionItem.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FundingDetailsPensionItem.kt:84)");
            }
            TextKt.m2626Text4IGK_g(tagData.getLabel(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsPensionItem$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7(AlertData alertData) {
        alertData.getOnClick().invoke();
        return Unit.INSTANCE;
    }

    private static final void FundingDetailsPensionItemPreview_FCT(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1062276798);
        ComposerKt.sourceInformation(startRestartGroup, "C(FundingDetailsPensionItemPreview_FCT)148@5929L476:FundingDetailsPensionItem.kt#13vzuu");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1062276798, i, -1, "com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsPensionItemPreview_FCT (FundingDetailsPensionItem.kt:148)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$FundingDetailsPensionItemKt.INSTANCE.m18070getLambda$562446022$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsPensionItemKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit FundingDetailsPensionItemPreview_FCT$lambda$13;
                    FundingDetailsPensionItemPreview_FCT$lambda$13 = FundingDetailsPensionItemKt.FundingDetailsPensionItemPreview_FCT$lambda$13(i, (Composer) obj, ((Integer) obj2).intValue());
                    return FundingDetailsPensionItemPreview_FCT$lambda$13;
                }
            });
        }
    }

    private static final void FundingDetailsPensionItemPreview_FCT_with_Tag(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-352926534);
        ComposerKt.sourceInformation(startRestartGroup, "C(FundingDetailsPensionItemPreview_FCT_with_Tag)167@6490L433:FundingDetailsPensionItem.kt#13vzuu");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-352926534, i, -1, "com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsPensionItemPreview_FCT_with_Tag (FundingDetailsPensionItem.kt:167)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$FundingDetailsPensionItemKt.INSTANCE.getLambda$1024007614$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsPensionItemKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit FundingDetailsPensionItemPreview_FCT_with_Tag$lambda$14;
                    FundingDetailsPensionItemPreview_FCT_with_Tag$lambda$14 = FundingDetailsPensionItemKt.FundingDetailsPensionItemPreview_FCT_with_Tag$lambda$14(i, (Composer) obj, ((Integer) obj2).intValue());
                    return FundingDetailsPensionItemPreview_FCT_with_Tag$lambda$14;
                }
            });
        }
    }

    private static final void FundingDetailsPensionItemPreview_FCT_with_Tag_amount(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-798672747);
        ComposerKt.sourceInformation(startRestartGroup, "C(FundingDetailsPensionItemPreview_FCT_with_Tag_amount)185@7015L537:FundingDetailsPensionItem.kt#13vzuu");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-798672747, i, -1, "com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsPensionItemPreview_FCT_with_Tag_amount (FundingDetailsPensionItem.kt:185)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$FundingDetailsPensionItemKt.INSTANCE.getLambda$1311863569$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsPensionItemKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit FundingDetailsPensionItemPreview_FCT_with_Tag_amount$lambda$15;
                    FundingDetailsPensionItemPreview_FCT_with_Tag_amount$lambda$15 = FundingDetailsPensionItemKt.FundingDetailsPensionItemPreview_FCT_with_Tag_amount$lambda$15(i, (Composer) obj, ((Integer) obj2).intValue());
                    return FundingDetailsPensionItemPreview_FCT_with_Tag_amount$lambda$15;
                }
            });
        }
    }

    private static final void FundingDetailsPensionItemPreview_SIPP(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(162648263);
        ComposerKt.sourceInformation(startRestartGroup, "C(FundingDetailsPensionItemPreview_SIPP)205@7629L482:FundingDetailsPensionItem.kt#13vzuu");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(162648263, i, -1, "com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsPensionItemPreview_SIPP (FundingDetailsPensionItem.kt:205)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$FundingDetailsPensionItemKt.INSTANCE.getLambda$1335848395$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsPensionItemKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit FundingDetailsPensionItemPreview_SIPP$lambda$16;
                    FundingDetailsPensionItemPreview_SIPP$lambda$16 = FundingDetailsPensionItemKt.FundingDetailsPensionItemPreview_SIPP$lambda$16(i, (Composer) obj, ((Integer) obj2).intValue());
                    return FundingDetailsPensionItemPreview_SIPP$lambda$16;
                }
            });
        }
    }

    private static final void FundingDetailsPensionItemPreview_RecurringContribution(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1179436212);
        ComposerKt.sourceInformation(startRestartGroup, "C(FundingDetailsPensionItemPreview_RecurringContribution)224@8205L482:FundingDetailsPensionItem.kt#13vzuu");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1179436212, i, -1, "com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsPensionItemPreview_RecurringContribution (FundingDetailsPensionItem.kt:224)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$FundingDetailsPensionItemKt.INSTANCE.m18069getLambda$2114695120$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsPensionItemKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit FundingDetailsPensionItemPreview_RecurringContribution$lambda$17;
                    FundingDetailsPensionItemPreview_RecurringContribution$lambda$17 = FundingDetailsPensionItemKt.FundingDetailsPensionItemPreview_RecurringContribution$lambda$17(i, (Composer) obj, ((Integer) obj2).intValue());
                    return FundingDetailsPensionItemPreview_RecurringContribution$lambda$17;
                }
            });
        }
    }

    private static final void FundingDetailsPensionItemPreview_Alert(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-183864125);
        ComposerKt.sourceInformation(startRestartGroup, "C(FundingDetailsPensionItemPreview_Alert)243@8765L693:FundingDetailsPensionItem.kt#13vzuu");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-183864125, i, -1, "com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsPensionItemPreview_Alert (FundingDetailsPensionItem.kt:243)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$FundingDetailsPensionItemKt.INSTANCE.getLambda$1825601599$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsPensionItemKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit FundingDetailsPensionItemPreview_Alert$lambda$18;
                    FundingDetailsPensionItemPreview_Alert$lambda$18 = FundingDetailsPensionItemKt.FundingDetailsPensionItemPreview_Alert$lambda$18(i, (Composer) obj, ((Integer) obj2).intValue());
                    return FundingDetailsPensionItemPreview_Alert$lambda$18;
                }
            });
        }
    }
}
