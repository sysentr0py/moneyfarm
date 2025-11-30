package com.moneyfarm.sections.account.fundingdetails.screens;

import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxScope;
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
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.SpanStyle;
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
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.composables.AlertCta;
import com.moneyfarm.ds.composables.AlertKt;
import com.moneyfarm.ds.composables.AlertStyle;
import com.moneyfarm.ds.composables.CardSimpleKt;
import com.moneyfarm.ds.composables.LinkSimpleKt;
import com.moneyfarm.ds.composables.LinkSimpleStyle;
import com.moneyfarm.ds.composables.MfShimmerKt;
import com.moneyfarm.ds.composables.MfTag;
import com.moneyfarm.ds.composables.UniconKt;
import com.moneyfarm.ds.composables.models.CardBorder;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.onfido.android.sdk.capture.utils.StringExtensionsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import net.zetetic.database.sqlcipher.SQLiteDatabase;
import org.apache.commons.lang3.StringUtils;

/* compiled from: FundingDetailsItem.kt */
@Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\u001a±\u0001\u0010\u0000\u001a\u00020\u00012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0007¢\u0006\u0002\u0010\u0017\u001a\r\u0010\u0018\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u0019\u001a\r\u0010\u001a\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u0019\u001a\r\u0010\u001b\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u0019\u001a\r\u0010\u001c\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u0019\u001a\r\u0010\u001d\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u0019\u001a\r\u0010\u001e\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u0019\u001a\r\u0010\u001f\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u0019\u001a\r\u0010 \u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u0019\u001a\r\u0010!\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u0019¨\u0006\""}, d2 = {"FundingDetailsItem", "", "testTagId", "", "header", "tag", "Lcom/moneyfarm/sections/account/fundingdetails/screens/TagData;", "title", "titleSuffix1", "titleSuffix2", "subTitle", "description", "descriptionSuffix", "footerStart", "Lcom/moneyfarm/sections/account/fundingdetails/screens/FooterStart;", "footerEnd", "Lcom/moneyfarm/sections/account/fundingdetails/screens/FooterEnd;", "link", "Lcom/moneyfarm/sections/account/fundingdetails/screens/LinkData;", "alert", "Lcom/moneyfarm/sections/account/fundingdetails/screens/AlertData;", "makeItShimmer", "", "(Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/sections/account/fundingdetails/screens/TagData;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/sections/account/fundingdetails/screens/FooterStart;Lcom/moneyfarm/sections/account/fundingdetails/screens/FooterEnd;Lcom/moneyfarm/sections/account/fundingdetails/screens/LinkData;Lcom/moneyfarm/sections/account/fundingdetails/screens/AlertData;ZLandroidx/compose/runtime/Composer;III)V", "FundingDetailsItemPreview_FCT", "(Landroidx/compose/runtime/Composer;I)V", "FundingDetailsItemPreview_FCT_with_Tag", "FundingDetailsItemPreview_FCT_with_Tag_amount", "FundingDetailsItemPreview_SIPP", "FundingDetailsItemPreview_RecurringContribution", "FundingDetailsItemPreview_BankAccount", "FundingDetailsItemPreview_BankAccount_Verify", "FundingDetailsItemPreview_Withdrawal", "FundingDetailsItemPreview_AllFields", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class FundingDetailsItemKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsItem$lambda$35(String str, String str2, TagData tagData, String str3, String str4, String str5, String str6, String str7, String str8, FooterStart footerStart, FooterEnd footerEnd, LinkData linkData, AlertData alertData, boolean z, int i, int i2, int i3, Composer composer, int i4) {
        FundingDetailsItem(str, str2, tagData, str3, str4, str5, str6, str7, str8, footerStart, footerEnd, linkData, alertData, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsItemPreview_AllFields$lambda$44(int i, Composer composer, int i2) {
        FundingDetailsItemPreview_AllFields(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsItemPreview_BankAccount$lambda$41(int i, Composer composer, int i2) {
        FundingDetailsItemPreview_BankAccount(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsItemPreview_BankAccount_Verify$lambda$42(int i, Composer composer, int i2) {
        FundingDetailsItemPreview_BankAccount_Verify(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsItemPreview_FCT$lambda$36(int i, Composer composer, int i2) {
        FundingDetailsItemPreview_FCT(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsItemPreview_FCT_with_Tag$lambda$37(int i, Composer composer, int i2) {
        FundingDetailsItemPreview_FCT_with_Tag(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsItemPreview_FCT_with_Tag_amount$lambda$38(int i, Composer composer, int i2) {
        FundingDetailsItemPreview_FCT_with_Tag_amount(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsItemPreview_RecurringContribution$lambda$40(int i, Composer composer, int i2) {
        FundingDetailsItemPreview_RecurringContribution(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsItemPreview_SIPP$lambda$39(int i, Composer composer, int i2) {
        FundingDetailsItemPreview_SIPP(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsItemPreview_Withdrawal$lambda$43(int i, Composer composer, int i2) {
        FundingDetailsItemPreview_Withdrawal(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02de  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void FundingDetailsItem(String str, String str2, TagData tagData, String str3, String str4, String str5, String str6, String str7, String str8, FooterStart footerStart, FooterEnd footerEnd, LinkData linkData, AlertData alertData, final boolean z, Composer composer, final int i, final int i2, final int i3) {
        String str9;
        int i4;
        String str10;
        int i5;
        TagData tagData2;
        int i6;
        String str11;
        int i7;
        String str12;
        int i8;
        String str13;
        int i9;
        String str14;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        Composer composer2;
        final String str15;
        final String str16;
        final AlertData alertData2;
        final TagData tagData3;
        final String str17;
        final String str18;
        final String str19;
        final String str20;
        final String str21;
        final String str22;
        final FooterStart footerStart2;
        final FooterEnd footerEnd2;
        final LinkData linkData2;
        ScopeUpdateScope endRestartGroup;
        Composer startRestartGroup = composer.startRestartGroup(-555542533);
        ComposerKt.sourceInformation(startRestartGroup, "C(FundingDetailsItem)N(testTagId,header,tag,title,titleSuffix1,titleSuffix2,subTitle,description,descriptionSuffix,footerStart,footerEnd,link,alert,makeItShimmer)109@4287L8795,104@4094L8988:FundingDetailsItem.kt#13vzuu");
        int i23 = i3 & 1;
        if (i23 != 0) {
            i4 = i | 6;
            str9 = str;
        } else if ((i & 6) == 0) {
            str9 = str;
            i4 = (startRestartGroup.changed(str9) ? 4 : 2) | i;
        } else {
            str9 = str;
            i4 = i;
        }
        int i24 = i3 & 2;
        if (i24 != 0) {
            i4 |= 48;
        } else if ((i & 48) == 0) {
            str10 = str2;
            i4 |= startRestartGroup.changed(str10) ? 32 : 16;
            i5 = i3 & 4;
            if (i5 == 0) {
                i4 |= 384;
            } else if ((i & 384) == 0) {
                tagData2 = tagData;
                i4 |= startRestartGroup.changedInstance(tagData2) ? 256 : 128;
                i6 = i3 & 8;
                if (i6 != 0) {
                    i4 |= 3072;
                } else if ((i & 3072) == 0) {
                    str11 = str3;
                    i4 |= startRestartGroup.changed(str11) ? 2048 : 1024;
                    i7 = i3 & 16;
                    if (i7 == 0) {
                        i4 |= 24576;
                    } else if ((i & 24576) == 0) {
                        str12 = str4;
                        i4 |= startRestartGroup.changed(str12) ? 16384 : 8192;
                        i8 = i3 & 32;
                        if (i8 != 0) {
                            i4 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                            str13 = str5;
                        } else {
                            str13 = str5;
                            if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                                i4 |= startRestartGroup.changed(str13) ? 131072 : 65536;
                            }
                        }
                        i9 = i3 & 64;
                        if (i9 != 0) {
                            i4 |= 1572864;
                            str14 = str6;
                        } else {
                            str14 = str6;
                            if ((i & 1572864) == 0) {
                                i4 |= startRestartGroup.changed(str14) ? 1048576 : 524288;
                            }
                        }
                        i10 = i3 & 128;
                        if (i10 != 0) {
                            i4 |= 12582912;
                        } else if ((i & 12582912) == 0) {
                            i11 = i10;
                            i4 |= startRestartGroup.changed(str7) ? 8388608 : 4194304;
                            i12 = i3 & 256;
                            if (i12 == 0) {
                                i4 |= 100663296;
                            } else if ((i & 100663296) == 0) {
                                i13 = i12;
                                i4 |= startRestartGroup.changed(str8) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
                                i14 = i3 & 512;
                                if (i14 != 0) {
                                    i4 |= 805306368;
                                } else if ((i & 805306368) == 0) {
                                    i15 = i14;
                                    i4 |= startRestartGroup.changed(footerStart) ? SQLiteDatabase.ENABLE_WRITE_AHEAD_LOGGING : SQLiteDatabase.CREATE_IF_NECESSARY;
                                    i16 = i3 & 1024;
                                    if (i16 == 0) {
                                        i18 = i2 | 6;
                                        i17 = i16;
                                    } else if ((i2 & 6) == 0) {
                                        i17 = i16;
                                        i18 = i2 | (startRestartGroup.changedInstance(footerEnd) ? 4 : 2);
                                    } else {
                                        i17 = i16;
                                        i18 = i2;
                                    }
                                    i19 = i3 & 2048;
                                    if (i19 == 0) {
                                        i18 |= 48;
                                        i20 = i19;
                                    } else if ((i2 & 48) == 0) {
                                        i20 = i19;
                                        i18 |= startRestartGroup.changedInstance(linkData) ? 32 : 16;
                                    } else {
                                        i20 = i19;
                                    }
                                    i21 = i18;
                                    i22 = i3 & 4096;
                                    if (i22 == 0) {
                                        i21 |= 384;
                                    } else if ((i2 & 384) == 0) {
                                        i21 |= startRestartGroup.changed(alertData) ? 256 : 128;
                                        if ((i2 & 3072) == 0) {
                                            i21 |= startRestartGroup.changed(z) ? 2048 : 1024;
                                        }
                                        if (!startRestartGroup.shouldExecute((i4 & 306783379) == 306783378 || (i21 & 1171) != 1170, i4 & 1)) {
                                            composer2 = startRestartGroup;
                                            composer2.skipToGroupEnd();
                                            str15 = str7;
                                            str16 = str8;
                                            alertData2 = alertData;
                                            tagData3 = tagData2;
                                            str17 = str11;
                                            str18 = str9;
                                            str19 = str12;
                                            str20 = str13;
                                            str21 = str10;
                                            str22 = str14;
                                            footerStart2 = footerStart;
                                            footerEnd2 = footerEnd;
                                            linkData2 = linkData;
                                        } else {
                                            final String str23 = i23 != 0 ? null : str9;
                                            final String str24 = i24 != 0 ? null : str10;
                                            final TagData tagData4 = i5 != 0 ? null : tagData2;
                                            final String str25 = i6 != 0 ? null : str11;
                                            final String str26 = i7 != 0 ? null : str12;
                                            final String str27 = i8 != 0 ? null : str13;
                                            final String str28 = i9 != 0 ? null : str14;
                                            final String str29 = i11 != 0 ? null : str7;
                                            final String str30 = i13 != 0 ? null : str8;
                                            final FooterStart footerStart3 = i15 != 0 ? null : footerStart;
                                            final FooterEnd footerEnd3 = i17 != 0 ? null : footerEnd;
                                            final LinkData linkData3 = i20 != 0 ? null : linkData;
                                            final AlertData alertData3 = i22 != 0 ? null : alertData;
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-555542533, i4, i21, "com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsItem (FundingDetailsItem.kt:103)");
                                            }
                                            CardSimpleKt.CardSimple(PaddingKt.m1222paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM()), CardBorder.Default.INSTANCE, null, ComposableLambdaKt.rememberComposableLambda(1933162221, true, new Function2() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsItemKt$$ExternalSyntheticLambda11
                                                @Override // kotlin.jvm.functions.Function2
                                                public final Object invoke(Object obj, Object obj2) {
                                                    Unit FundingDetailsItem$lambda$34;
                                                    FundingDetailsItem$lambda$34 = FundingDetailsItemKt.FundingDetailsItem$lambda$34(z, alertData3, str24, tagData4, str25, str28, str29, footerStart3, footerEnd3, linkData3, str23, str26, str27, str30, (Composer) obj, ((Integer) obj2).intValue());
                                                    return FundingDetailsItem$lambda$34;
                                                }
                                            }, startRestartGroup, 54), startRestartGroup, 3120, 4);
                                            composer2 = startRestartGroup;
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                            alertData2 = alertData3;
                                            str21 = str24;
                                            tagData3 = tagData4;
                                            str17 = str25;
                                            str22 = str28;
                                            str15 = str29;
                                            footerStart2 = footerStart3;
                                            footerEnd2 = footerEnd3;
                                            linkData2 = linkData3;
                                            str18 = str23;
                                            str19 = str26;
                                            str20 = str27;
                                            str16 = str30;
                                        }
                                        endRestartGroup = composer2.endRestartGroup();
                                        if (endRestartGroup != null) {
                                            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsItemKt$$ExternalSyntheticLambda12
                                                @Override // kotlin.jvm.functions.Function2
                                                public final Object invoke(Object obj, Object obj2) {
                                                    Unit FundingDetailsItem$lambda$35;
                                                    FundingDetailsItem$lambda$35 = FundingDetailsItemKt.FundingDetailsItem$lambda$35(str18, str21, tagData3, str17, str19, str20, str22, str15, str16, footerStart2, footerEnd2, linkData2, alertData2, z, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                                                    return FundingDetailsItem$lambda$35;
                                                }
                                            });
                                            return;
                                        }
                                        return;
                                    }
                                    if ((i2 & 3072) == 0) {
                                    }
                                    if (!startRestartGroup.shouldExecute((i4 & 306783379) == 306783378 || (i21 & 1171) != 1170, i4 & 1)) {
                                    }
                                    endRestartGroup = composer2.endRestartGroup();
                                    if (endRestartGroup != null) {
                                    }
                                }
                                i15 = i14;
                                i16 = i3 & 1024;
                                if (i16 == 0) {
                                }
                                i19 = i3 & 2048;
                                if (i19 == 0) {
                                }
                                i21 = i18;
                                i22 = i3 & 4096;
                                if (i22 == 0) {
                                }
                                if ((i2 & 3072) == 0) {
                                }
                                if (!startRestartGroup.shouldExecute((i4 & 306783379) == 306783378 || (i21 & 1171) != 1170, i4 & 1)) {
                                }
                                endRestartGroup = composer2.endRestartGroup();
                                if (endRestartGroup != null) {
                                }
                            }
                            i13 = i12;
                            i14 = i3 & 512;
                            if (i14 != 0) {
                            }
                            i15 = i14;
                            i16 = i3 & 1024;
                            if (i16 == 0) {
                            }
                            i19 = i3 & 2048;
                            if (i19 == 0) {
                            }
                            i21 = i18;
                            i22 = i3 & 4096;
                            if (i22 == 0) {
                            }
                            if ((i2 & 3072) == 0) {
                            }
                            if (!startRestartGroup.shouldExecute((i4 & 306783379) == 306783378 || (i21 & 1171) != 1170, i4 & 1)) {
                            }
                            endRestartGroup = composer2.endRestartGroup();
                            if (endRestartGroup != null) {
                            }
                        }
                        i11 = i10;
                        i12 = i3 & 256;
                        if (i12 == 0) {
                        }
                        i13 = i12;
                        i14 = i3 & 512;
                        if (i14 != 0) {
                        }
                        i15 = i14;
                        i16 = i3 & 1024;
                        if (i16 == 0) {
                        }
                        i19 = i3 & 2048;
                        if (i19 == 0) {
                        }
                        i21 = i18;
                        i22 = i3 & 4096;
                        if (i22 == 0) {
                        }
                        if ((i2 & 3072) == 0) {
                        }
                        if (!startRestartGroup.shouldExecute((i4 & 306783379) == 306783378 || (i21 & 1171) != 1170, i4 & 1)) {
                        }
                        endRestartGroup = composer2.endRestartGroup();
                        if (endRestartGroup != null) {
                        }
                    }
                    str12 = str4;
                    i8 = i3 & 32;
                    if (i8 != 0) {
                    }
                    i9 = i3 & 64;
                    if (i9 != 0) {
                    }
                    i10 = i3 & 128;
                    if (i10 != 0) {
                    }
                    i11 = i10;
                    i12 = i3 & 256;
                    if (i12 == 0) {
                    }
                    i13 = i12;
                    i14 = i3 & 512;
                    if (i14 != 0) {
                    }
                    i15 = i14;
                    i16 = i3 & 1024;
                    if (i16 == 0) {
                    }
                    i19 = i3 & 2048;
                    if (i19 == 0) {
                    }
                    i21 = i18;
                    i22 = i3 & 4096;
                    if (i22 == 0) {
                    }
                    if ((i2 & 3072) == 0) {
                    }
                    if (!startRestartGroup.shouldExecute((i4 & 306783379) == 306783378 || (i21 & 1171) != 1170, i4 & 1)) {
                    }
                    endRestartGroup = composer2.endRestartGroup();
                    if (endRestartGroup != null) {
                    }
                }
                str11 = str3;
                i7 = i3 & 16;
                if (i7 == 0) {
                }
                str12 = str4;
                i8 = i3 & 32;
                if (i8 != 0) {
                }
                i9 = i3 & 64;
                if (i9 != 0) {
                }
                i10 = i3 & 128;
                if (i10 != 0) {
                }
                i11 = i10;
                i12 = i3 & 256;
                if (i12 == 0) {
                }
                i13 = i12;
                i14 = i3 & 512;
                if (i14 != 0) {
                }
                i15 = i14;
                i16 = i3 & 1024;
                if (i16 == 0) {
                }
                i19 = i3 & 2048;
                if (i19 == 0) {
                }
                i21 = i18;
                i22 = i3 & 4096;
                if (i22 == 0) {
                }
                if ((i2 & 3072) == 0) {
                }
                if (!startRestartGroup.shouldExecute((i4 & 306783379) == 306783378 || (i21 & 1171) != 1170, i4 & 1)) {
                }
                endRestartGroup = composer2.endRestartGroup();
                if (endRestartGroup != null) {
                }
            }
            tagData2 = tagData;
            i6 = i3 & 8;
            if (i6 != 0) {
            }
            str11 = str3;
            i7 = i3 & 16;
            if (i7 == 0) {
            }
            str12 = str4;
            i8 = i3 & 32;
            if (i8 != 0) {
            }
            i9 = i3 & 64;
            if (i9 != 0) {
            }
            i10 = i3 & 128;
            if (i10 != 0) {
            }
            i11 = i10;
            i12 = i3 & 256;
            if (i12 == 0) {
            }
            i13 = i12;
            i14 = i3 & 512;
            if (i14 != 0) {
            }
            i15 = i14;
            i16 = i3 & 1024;
            if (i16 == 0) {
            }
            i19 = i3 & 2048;
            if (i19 == 0) {
            }
            i21 = i18;
            i22 = i3 & 4096;
            if (i22 == 0) {
            }
            if ((i2 & 3072) == 0) {
            }
            if (!startRestartGroup.shouldExecute((i4 & 306783379) == 306783378 || (i21 & 1171) != 1170, i4 & 1)) {
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        str10 = str2;
        i5 = i3 & 4;
        if (i5 == 0) {
        }
        tagData2 = tagData;
        i6 = i3 & 8;
        if (i6 != 0) {
        }
        str11 = str3;
        i7 = i3 & 16;
        if (i7 == 0) {
        }
        str12 = str4;
        i8 = i3 & 32;
        if (i8 != 0) {
        }
        i9 = i3 & 64;
        if (i9 != 0) {
        }
        i10 = i3 & 128;
        if (i10 != 0) {
        }
        i11 = i10;
        i12 = i3 & 256;
        if (i12 == 0) {
        }
        i13 = i12;
        i14 = i3 & 512;
        if (i14 != 0) {
        }
        i15 = i14;
        i16 = i3 & 1024;
        if (i16 == 0) {
        }
        i19 = i3 & 2048;
        if (i19 == 0) {
        }
        i21 = i18;
        i22 = i3 & 4096;
        if (i22 == 0) {
        }
        if ((i2 & 3072) == 0) {
        }
        if (!startRestartGroup.shouldExecute((i4 & 306783379) == 306783378 || (i21 & 1171) != 1170, i4 & 1)) {
        }
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsItem$lambda$34(boolean z, AlertData alertData, String str, final TagData tagData, String str2, String str3, String str4, FooterStart footerStart, final FooterEnd footerEnd, final LinkData linkData, String str5, String str6, String str7, String str8, Composer composer, int i) {
        int i2;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        Modifier.Companion companion;
        String str14;
        int i3;
        String str15;
        AnnotatedString.Builder builder;
        int pushStyle;
        Modifier.Companion companion2;
        int i4;
        boolean z2;
        ComposableLambda composableLambda;
        String str16;
        int i5;
        int i6;
        AlertCta.Link link;
        Composer composer2 = composer;
        ComposerKt.sourceInformation(composer2, "C110@4297L8779:FundingDetailsItem.kt#13vzuu");
        if (!composer2.shouldExecute((i & 3) != 2, i & 1)) {
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1933162221, i, -1, "com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsItem.<anonymous> (FundingDetailsItem.kt:110)");
            }
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, 0);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer2, fillMaxWidth$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                composer2.createNode(constructor);
            } else {
                composer2.useNode();
            }
            Composer m5397constructorimpl = Updater.m5397constructorimpl(composer2);
            Updater.m5404setimpl(m5397constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, -1069383617, "C114@4393L8086:FundingDetailsItem.kt#13vzuu");
            Modifier fillMaxWidth$default2 = SizeKt.fillMaxWidth$default(PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM()), 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, 0);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer2, fillMaxWidth$default2);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                composer2.createNode(constructor2);
            } else {
                composer2.useNode();
            }
            Composer m5397constructorimpl2 = Updater.m5397constructorimpl(composer2);
            Updater.m5404setimpl(m5397constructorimpl2, columnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl2.getInserting() || !Intrinsics.areEqual(m5397constructorimpl2.rememberedValue(), Integer.valueOf(hashCode2))) {
                m5397constructorimpl2.updateRememberedValue(Integer.valueOf(hashCode2));
                m5397constructorimpl2.apply(Integer.valueOf(hashCode2), setCompositeKeyHash2);
            }
            Updater.m5404setimpl(m5397constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, 697281665, "C:FundingDetailsItem.kt#13vzuu");
            if (StringExtensionsKt.isNotNullOrEmpty(str) || tagData != null) {
                composer2.startReplaceGroup(697131810);
                ComposerKt.sourceInformation(composer2, "120@4620L1567");
                Modifier m1225paddingqDBjuR0$default = PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), 7, null);
                ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer2, 0);
                ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
                Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(composer2, m1225paddingqDBjuR0$default);
                Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    composer2.createNode(constructor3);
                } else {
                    composer2.useNode();
                }
                Composer m5397constructorimpl3 = Updater.m5397constructorimpl(composer2);
                Updater.m5404setimpl(m5397constructorimpl3, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5404setimpl(m5397constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m5397constructorimpl3.getInserting() || !Intrinsics.areEqual(m5397constructorimpl3.rememberedValue(), Integer.valueOf(hashCode3))) {
                    m5397constructorimpl3.updateRememberedValue(Integer.valueOf(hashCode3));
                    m5397constructorimpl3.apply(Integer.valueOf(hashCode3), setCompositeKeyHash3);
                }
                Updater.m5404setimpl(m5397constructorimpl3, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, 521080359, "C132@5225L38:FundingDetailsItem.kt#13vzuu");
                if (str == null) {
                    composer2.startReplaceGroup(521058130);
                    composer2.endReplaceGroup();
                    str9 = "C101@5233L9:Row.kt#2w3rfo";
                    str12 = "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo";
                    str13 = "";
                    str10 = " - ";
                    str11 = "CC(remember):FundingDetailsItem.kt#9igjgp";
                    i2 = 0;
                } else {
                    composer2.startReplaceGroup(521058131);
                    ComposerKt.sourceInformation(composer2, "*127@4933L58,128@5048L10,129@5121L6,124@4795L379");
                    i2 = 0;
                    str9 = "C101@5233L9:Row.kt#2w3rfo";
                    str10 = " - ";
                    str11 = "CC(remember):FundingDetailsItem.kt#9igjgp";
                    str12 = "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo";
                    str13 = "";
                    TextKt.m2626Text4IGK_g(str, MfShimmerKt.m12098mfShimmerFAJjwEA(Modifier.INSTANCE, z, 0L, RectangleShapeKt.getRectangleShape(), 0L, null, null, composer, 3078, 58), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getLabel().m12661getLight0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getBody2(), composer, 0, 0, 65528);
                    composer2 = composer;
                    Unit unit = Unit.INSTANCE;
                    composer2.endReplaceGroup();
                    Unit unit2 = Unit.INSTANCE;
                }
                SpacerKt.Spacer(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), composer2, i2);
                if (!z) {
                    if ((tagData != null ? tagData.getLabel() : null) != null && str != null) {
                        composer2.startReplaceGroup(521652153);
                        ComposerKt.sourceInformation(composer2, "146@6060L79,134@5384L755");
                        MfTag mfTag = MfTag.INSTANCE;
                        MfTag.Style style = tagData.getStyle();
                        if (tagData.getOnClick() != null) {
                            composer2.startReplaceGroup(521794846);
                            ComposerKt.sourceInformation(composer2, "137@5570L24");
                            Modifier.Companion companion3 = Modifier.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composer2, 293928464, str11);
                            boolean changedInstance = composer2.changedInstance(tagData);
                            Object rememberedValue = composer2.rememberedValue();
                            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsItemKt$$ExternalSyntheticLambda13
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        Unit FundingDetailsItem$lambda$34$lambda$33$lambda$31$lambda$4$lambda$2$lambda$1;
                                        FundingDetailsItem$lambda$34$lambda$33$lambda$31$lambda$4$lambda$2$lambda$1 = FundingDetailsItemKt.FundingDetailsItem$lambda$34$lambda$33$lambda$31$lambda$4$lambda$2$lambda$1(TagData.this);
                                        return FundingDetailsItem$lambda$34$lambda$33$lambda$31$lambda$4$lambda$2$lambda$1;
                                    }
                                };
                                composer2.updateRememberedValue(rememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            companion = TestTagKt.testTag(ClickableKt.m687clickableoSLSa3U$default(companion3, false, null, null, null, (Function0) rememberedValue, 15, null), str5 == null ? str13 : str5);
                            composer2.endReplaceGroup();
                        } else {
                            composer2.startReplaceGroup(521937818);
                            composer2.endReplaceGroup();
                            companion = Modifier.INSTANCE;
                        }
                        Composer composer3 = composer2;
                        mfTag.WithText(style, companion, tagData.getIcon() != null ? ComposableSingletons$FundingDetailsItemKt.INSTANCE.getLambda$1015289031$app_playStoreRelease() : null, ComposableLambdaKt.rememberComposableLambda(1317669462, true, new Function2() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsItemKt$$ExternalSyntheticLambda14
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                Unit FundingDetailsItem$lambda$34$lambda$33$lambda$31$lambda$4$lambda$3;
                                FundingDetailsItem$lambda$34$lambda$33$lambda$31$lambda$4$lambda$3 = FundingDetailsItemKt.FundingDetailsItem$lambda$34$lambda$33$lambda$31$lambda$4$lambda$3(TagData.this, (Composer) obj, ((Integer) obj2).intValue());
                                return FundingDetailsItem$lambda$34$lambda$33$lambda$31$lambda$4$lambda$3;
                            }
                        }, composer2, 54), composer3, (MfTag.$stable << 12) | 3072, 0);
                        composer2 = composer3;
                        composer2.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endReplaceGroup();
                    }
                }
                composer2.startReplaceGroup(516320618);
                composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endReplaceGroup();
            } else {
                composer2.startReplaceGroup(692519785);
                composer2.endReplaceGroup();
                str9 = "C101@5233L9:Row.kt#2w3rfo";
                str11 = "CC(remember):FundingDetailsItem.kt#9igjgp";
                str12 = "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo";
                str13 = "";
                str10 = " - ";
            }
            if (str2 == null) {
                composer2.startReplaceGroup(698773848);
                composer2.endReplaceGroup();
                str14 = str9;
                str15 = str12;
                i3 = -1159599143;
            } else {
                composer2.startReplaceGroup(698773849);
                ComposerKt.sourceInformation(composer2, "*153@6255L2340");
                Modifier m1225paddingqDBjuR0$default2 = PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), 7, null);
                String str17 = str12;
                ComposerKt.sourceInformationMarkerStart(composer2, 844473419, str17);
                MeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer2, 0);
                ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                CompositionLocalMap currentCompositionLocalMap4 = composer2.getCurrentCompositionLocalMap();
                Modifier materializeModifier4 = ComposedModifierKt.materializeModifier(composer2, m1225paddingqDBjuR0$default2);
                Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    composer2.createNode(constructor4);
                } else {
                    composer2.useNode();
                }
                Composer m5397constructorimpl4 = Updater.m5397constructorimpl(composer2);
                Updater.m5404setimpl(m5397constructorimpl4, rowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5404setimpl(m5397constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m5397constructorimpl4.getInserting() || !Intrinsics.areEqual(m5397constructorimpl4.rememberedValue(), Integer.valueOf(hashCode4))) {
                    m5397constructorimpl4.updateRememberedValue(Integer.valueOf(hashCode4));
                    m5397constructorimpl4.apply(Integer.valueOf(hashCode4), setCompositeKeyHash4);
                }
                Updater.m5404setimpl(m5397constructorimpl4, materializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                str14 = str9;
                ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, str14);
                RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, 1431741699, "C159@6545L58,156@6388L1239,176@7652L38:FundingDetailsItem.kt#13vzuu");
                i3 = -1159599143;
                str15 = str17;
                Modifier m12098mfShimmerFAJjwEA = MfShimmerKt.m12098mfShimmerFAJjwEA(PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM(), 7, null), z, 0L, RectangleShapeKt.getRectangleShape(), 0L, null, null, composer, 3072, 58);
                composer.startReplaceGroup(46192056);
                ComposerKt.sourceInformation(composer, "*161@6728L10,161@6784L6");
                builder = new AnnotatedString.Builder(0, 1, null);
                pushStyle = builder.pushStyle(SpanStyle.m8214copyGSF8kmg$default(MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getH5().toSpanStyle(), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 65534, null));
                try {
                    builder.append(str2);
                    Unit unit3 = Unit.INSTANCE;
                    builder.pop(pushStyle);
                    if (str6 == null) {
                        composer.startReplaceGroup(2067318194);
                        composer.endReplaceGroup();
                    } else {
                        composer.startReplaceGroup(2067318195);
                        ComposerKt.sourceInformation(composer, "*165@7019L10,165@7078L6");
                        pushStyle = builder.pushStyle(SpanStyle.m8214copyGSF8kmg$default(MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getBody1().toSpanStyle(), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getParagraph().m12677getLight0d7_KjU(), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 65534, null));
                        try {
                            builder.append(StringUtils.SPACE + str6);
                            Unit unit4 = Unit.INSTANCE;
                            builder.pop(pushStyle);
                            Unit unit5 = Unit.INSTANCE;
                            composer.endReplaceGroup();
                            Unit unit6 = Unit.INSTANCE;
                        } finally {
                        }
                    }
                    if (str7 == null) {
                        composer.startReplaceGroup(2067654358);
                        composer.endReplaceGroup();
                    } else {
                        composer.startReplaceGroup(2067654359);
                        ComposerKt.sourceInformation(composer, "*170@7358L10,170@7417L6");
                        pushStyle = builder.pushStyle(SpanStyle.m8214copyGSF8kmg$default(MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getBody2().toSpanStyle(), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getLabel().m12661getLight0d7_KjU(), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 65534, null));
                        try {
                            builder.append(StringUtils.SPACE + str7);
                            Unit unit7 = Unit.INSTANCE;
                            builder.pop(pushStyle);
                            Unit unit8 = Unit.INSTANCE;
                            composer.endReplaceGroup();
                            Unit unit9 = Unit.INSTANCE;
                        } finally {
                        }
                    }
                    AnnotatedString annotatedString = builder.toAnnotatedString();
                    composer.endReplaceGroup();
                    TextKt.m2627TextIbK3jfQ(annotatedString, m12098mfShimmerFAJjwEA, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, null, composer, 0, 0, 262140);
                    SpacerKt.Spacer(RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null), composer, 0);
                    if (!z) {
                        if ((tagData != null ? tagData.getLabel() : null) != null && str == null) {
                            composer.startReplaceGroup(1433074605);
                            ComposerKt.sourceInformation(composer, "190@8468L79,178@7811L736");
                            MfTag mfTag2 = MfTag.INSTANCE;
                            MfTag.Style style2 = tagData.getStyle();
                            if (tagData.getOnClick() != null) {
                                composer.startReplaceGroup(1433217887);
                                ComposerKt.sourceInformation(composer, "181@7997L24");
                                Modifier.Companion companion4 = Modifier.INSTANCE;
                                ComposerKt.sourceInformationMarkerStart(composer, 46234543, str11);
                                boolean changedInstance2 = composer.changedInstance(tagData);
                                Object rememberedValue2 = composer.rememberedValue();
                                if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                    rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsItemKt$$ExternalSyntheticLambda15
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            Unit FundingDetailsItem$lambda$34$lambda$33$lambda$31$lambda$16$lambda$15$lambda$12$lambda$11;
                                            FundingDetailsItem$lambda$34$lambda$33$lambda$31$lambda$16$lambda$15$lambda$12$lambda$11 = FundingDetailsItemKt.FundingDetailsItem$lambda$34$lambda$33$lambda$31$lambda$16$lambda$15$lambda$12$lambda$11(TagData.this);
                                            return FundingDetailsItem$lambda$34$lambda$33$lambda$31$lambda$16$lambda$15$lambda$12$lambda$11;
                                        }
                                    };
                                    composer.updateRememberedValue(rememberedValue2);
                                }
                                ComposerKt.sourceInformationMarkerEnd(composer);
                                companion2 = TestTagKt.testTag(ClickableKt.m687clickableoSLSa3U$default(companion4, false, null, null, null, (Function0) rememberedValue2, 15, null), str5 == null ? str13 : str5);
                                composer.endReplaceGroup();
                            } else {
                                composer.startReplaceGroup(1433360859);
                                composer.endReplaceGroup();
                                companion2 = Modifier.INSTANCE;
                            }
                            Modifier modifier = companion2;
                            if (tagData.getIcon() != null) {
                                composer.startReplaceGroup(1433504141);
                                ComposerKt.sourceInformation(composer, "186@8267L54");
                                i4 = 54;
                                z2 = true;
                                composableLambda = ComposableLambdaKt.rememberComposableLambda(-336269464, true, new Function3() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsItemKt$$ExternalSyntheticLambda16
                                    @Override // kotlin.jvm.functions.Function3
                                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                                        Unit FundingDetailsItem$lambda$34$lambda$33$lambda$31$lambda$16$lambda$15$lambda$13;
                                        FundingDetailsItem$lambda$34$lambda$33$lambda$31$lambda$16$lambda$15$lambda$13 = FundingDetailsItemKt.FundingDetailsItem$lambda$34$lambda$33$lambda$31$lambda$16$lambda$15$lambda$13(TagData.this, (BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                        return FundingDetailsItem$lambda$34$lambda$33$lambda$31$lambda$16$lambda$15$lambda$13;
                                    }
                                }, composer, 54);
                                composer.endReplaceGroup();
                            } else {
                                i4 = 54;
                                z2 = true;
                                composer.startReplaceGroup(1433633535);
                                composer.endReplaceGroup();
                                composableLambda = null;
                            }
                            mfTag2.WithText(style2, modifier, composableLambda, ComposableLambdaKt.rememberComposableLambda(-877218183, z2, new Function2() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsItemKt$$ExternalSyntheticLambda17
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    Unit FundingDetailsItem$lambda$34$lambda$33$lambda$31$lambda$16$lambda$15$lambda$14;
                                    FundingDetailsItem$lambda$34$lambda$33$lambda$31$lambda$16$lambda$15$lambda$14 = FundingDetailsItemKt.FundingDetailsItem$lambda$34$lambda$33$lambda$31$lambda$16$lambda$15$lambda$14(TagData.this, (Composer) obj, ((Integer) obj2).intValue());
                                    return FundingDetailsItem$lambda$34$lambda$33$lambda$31$lambda$16$lambda$15$lambda$14;
                                }
                            }, composer, i4), composer, (MfTag.$stable << 12) | 3072, 0);
                            composer2 = composer;
                            composer2.endReplaceGroup();
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            composer2.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            Unit unit10 = Unit.INSTANCE;
                            composer2.endReplaceGroup();
                            Unit unit11 = Unit.INSTANCE;
                        }
                    }
                    composer2 = composer;
                    composer2.startReplaceGroup(1425336075);
                    composer2.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    Unit unit102 = Unit.INSTANCE;
                    composer2.endReplaceGroup();
                    Unit unit112 = Unit.INSTANCE;
                } finally {
                }
            }
            if (str3 == null) {
                composer2.startReplaceGroup(701103653);
                composer2.endReplaceGroup();
            } else {
                composer2.startReplaceGroup(701103654);
                ComposerKt.sourceInformation(composer2, "*200@8786L58,201@8893L10,202@8958L6,197@8666L343");
                TextKt.m2626Text4IGK_g(str3, MfShimmerKt.m12098mfShimmerFAJjwEA(Modifier.INSTANCE, z, 0L, RectangleShapeKt.getRectangleShape(), 0L, null, null, composer, 3078, 58), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getParagraph().m12679getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getBody1(), composer, 0, 0, 65528);
                composer2 = composer;
                Unit unit12 = Unit.INSTANCE;
                composer2.endReplaceGroup();
                Unit unit13 = Unit.INSTANCE;
            }
            if (str4 == null) {
                composer2.startReplaceGroup(701531639);
                composer2.endReplaceGroup();
                str16 = str14;
                i5 = i3;
            } else {
                composer2.startReplaceGroup(701531640);
                ComposerKt.sourceInformation(composer2, "*218@9808L58,206@9083L805");
                composer2.startReplaceGroup(1269557822);
                ComposerKt.sourceInformation(composer2, "*208@9204L10,208@9264L6");
                builder = new AnnotatedString.Builder(0, 1, null);
                pushStyle = builder.pushStyle(SpanStyle.m8214copyGSF8kmg$default(MoneyfarmTheme.INSTANCE.getTypography(composer2, MoneyfarmTheme.$stable).getLabel2().toSpanStyle(), MoneyfarmTheme.INSTANCE.getColors(composer2, MoneyfarmTheme.$stable).getText().getParagraph().m12679getRegular0d7_KjU(), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 65534, null));
                try {
                    builder.append(str4);
                    Unit unit14 = Unit.INSTANCE;
                    if (str8 == null) {
                        composer2.startReplaceGroup(-1658614558);
                        composer2.endReplaceGroup();
                    } else {
                        composer2.startReplaceGroup(-1658614557);
                        ComposerKt.sourceInformation(composer2, "*212@9498L10,212@9557L6");
                        pushStyle = builder.pushStyle(SpanStyle.m8214copyGSF8kmg$default(MoneyfarmTheme.INSTANCE.getTypography(composer2, MoneyfarmTheme.$stable).getBody2().toSpanStyle(), MoneyfarmTheme.INSTANCE.getColors(composer2, MoneyfarmTheme.$stable).getText().getParagraph().m12679getRegular0d7_KjU(), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 65534, null));
                        try {
                            builder.append(str10 + str8);
                            Unit unit15 = Unit.INSTANCE;
                            builder.pop(pushStyle);
                            Unit unit16 = Unit.INSTANCE;
                            composer2.endReplaceGroup();
                            Unit unit17 = Unit.INSTANCE;
                        } finally {
                        }
                    }
                    AnnotatedString annotatedString2 = builder.toAnnotatedString();
                    composer2.endReplaceGroup();
                    str16 = str14;
                    i5 = i3;
                    TextKt.m2627TextIbK3jfQ(annotatedString2, MfShimmerKt.m12098mfShimmerFAJjwEA(Modifier.INSTANCE, z, 0L, RectangleShapeKt.getRectangleShape(), 0L, null, null, composer2, 3078, 58), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, null, composer, 0, 0, 262140);
                    composer2 = composer;
                    Unit unit18 = Unit.INSTANCE;
                    composer2.endReplaceGroup();
                    Unit unit19 = Unit.INSTANCE;
                } finally {
                }
            }
            if (footerStart == null && footerEnd == null) {
                i6 = 692519785;
                composer2.startReplaceGroup(692519785);
            } else {
                i6 = 692519785;
                composer2.startReplaceGroup(702475528);
                ComposerKt.sourceInformation(composer2, "222@9991L2073");
                Modifier.Companion companion5 = Modifier.INSTANCE;
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(composer2, 844473419, str15);
                MeasurePolicy rowMeasurePolicy3 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer2, 48);
                ComposerKt.sourceInformationMarkerStart(composer2, i5, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                CompositionLocalMap currentCompositionLocalMap5 = composer2.getCurrentCompositionLocalMap();
                Modifier materializeModifier5 = ComposedModifierKt.materializeModifier(composer2, companion5);
                Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    composer2.createNode(constructor5);
                } else {
                    composer2.useNode();
                }
                Composer m5397constructorimpl5 = Updater.m5397constructorimpl(composer2);
                Updater.m5404setimpl(m5397constructorimpl5, rowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5404setimpl(m5397constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m5397constructorimpl5.getInserting() || !Intrinsics.areEqual(m5397constructorimpl5.rememberedValue(), Integer.valueOf(hashCode5))) {
                    m5397constructorimpl5.updateRememberedValue(Integer.valueOf(hashCode5));
                    m5397constructorimpl5.apply(Integer.valueOf(hashCode5), setCompositeKeyHash5);
                }
                Updater.m5404setimpl(m5397constructorimpl5, materializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, str16);
                RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, 609831738, "C236@10773L38:FundingDetailsItem.kt#13vzuu");
                if (footerStart == null) {
                    composer2.startReplaceGroup(599693683);
                } else {
                    composer2.startReplaceGroup(609815648);
                    ComposerKt.sourceInformation(composer2, "230@10424L58,232@10597L10,233@10667L6,227@10215L507");
                    TextKt.m2626Text4IGK_g(footerStart.getLabel(), MfShimmerKt.m12098mfShimmerFAJjwEA(BlurKt.m5605blurF8QBwvs(Modifier.INSTANCE, footerStart.m18077getBlurRadiusD9Ej5fM(), BlurredEdgeTreatment.INSTANCE.m5615getUnboundedGoahg()), z, 0L, RectangleShapeKt.getRectangleShape(), 0L, null, null, composer2, 3072, 58), MoneyfarmTheme.INSTANCE.getColors(composer2, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer2, MoneyfarmTheme.$stable).getH5(), composer, 0, 0, 65528);
                    composer2 = composer;
                }
                composer2.endReplaceGroup();
                SpacerKt.Spacer(RowScope.weight$default(rowScopeInstance3, Modifier.INSTANCE, 1.0f, false, 2, null), composer2, 0);
                if (footerEnd != null) {
                    composer2.startReplaceGroup(1682261646);
                    ComposerKt.sourceInformation(composer2, "240@10994L31,241@11063L58,243@11234L10,244@11307L6,238@10889L475");
                    Modifier.Companion companion6 = Modifier.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer2, 1682264814, str11);
                    boolean changedInstance3 = composer2.changedInstance(footerEnd);
                    Object rememberedValue3 = composer2.rememberedValue();
                    if (changedInstance3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue3 = new Function0() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsItemKt$$ExternalSyntheticLambda18
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit FundingDetailsItem$lambda$34$lambda$33$lambda$31$lambda$28$lambda$24$lambda$23;
                                FundingDetailsItem$lambda$34$lambda$33$lambda$31$lambda$28$lambda$24$lambda$23 = FundingDetailsItemKt.FundingDetailsItem$lambda$34$lambda$33$lambda$31$lambda$28$lambda$24$lambda$23(FooterEnd.this);
                                return FundingDetailsItem$lambda$34$lambda$33$lambda$31$lambda$28$lambda$24$lambda$23;
                            }
                        };
                        composer2.updateRememberedValue(rememberedValue3);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    TextKt.m2626Text4IGK_g(footerEnd.getLabel(), MfShimmerKt.m12098mfShimmerFAJjwEA(ClickableKt.m687clickableoSLSa3U$default(companion6, false, null, null, null, (Function0) rememberedValue3, 15, null), z, 0L, RectangleShapeKt.getRectangleShape(), 0L, null, null, composer2, 3072, 58), MoneyfarmTheme.INSTANCE.getColors(composer2, MoneyfarmTheme.$stable).getText().getParagraph().m12677getLight0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer2, MoneyfarmTheme.$stable).getBody2(), composer, 0, 0, 65528);
                    composer2 = composer;
                    if (footerEnd.getIcon() == null) {
                        composer2.startReplaceGroup(611031219);
                        composer2.endReplaceGroup();
                    } else {
                        composer2.startReplaceGroup(611031220);
                        ComposerKt.sourceInformation(composer2, "*250@11648L6,253@11843L31,247@11447L539");
                        HugeIcons icon = HugeIcons.INSTANCE.getIcon("information-circle");
                        long m12588getStrong0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer2, MoneyfarmTheme.$stable).getInterface().getNeutral().m12588getStrong0d7_KjU();
                        Modifier m1273size3ABfNKs = SizeKt.m1273size3ABfNKs(Modifier.INSTANCE, Dp.m8848constructorimpl(14));
                        ComposerKt.sourceInformationMarkerStart(composer2, -1095283811, str11);
                        boolean changedInstance4 = composer2.changedInstance(footerEnd);
                        Object rememberedValue4 = composer2.rememberedValue();
                        if (changedInstance4 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                            rememberedValue4 = new Function0() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsItemKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    Unit FundingDetailsItem$lambda$34$lambda$33$lambda$31$lambda$28$lambda$27$lambda$26$lambda$25;
                                    FundingDetailsItem$lambda$34$lambda$33$lambda$31$lambda$28$lambda$27$lambda$26$lambda$25 = FundingDetailsItemKt.FundingDetailsItem$lambda$34$lambda$33$lambda$31$lambda$28$lambda$27$lambda$26$lambda$25(FooterEnd.this);
                                    return FundingDetailsItem$lambda$34$lambda$33$lambda$31$lambda$28$lambda$27$lambda$26$lambda$25;
                                }
                            };
                            composer2.updateRememberedValue(rememberedValue4);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        UniconKt.m12227UniconfWhpE4E(icon, null, PaddingKt.m1225paddingqDBjuR0$default(ClickableKt.m687clickableoSLSa3U$default(m1273size3ABfNKs, false, null, null, null, (Function0) rememberedValue4, 15, null), Dimens.Spacing.INSTANCE.m12350getXxxsD9Ej5fM(), 0.0f, 0.0f, 0.0f, 14, null), m12588getStrong0d7_KjU, false, 0, composer, HugeIcons.$stable | 48, 48);
                        composer2 = composer;
                        Unit unit20 = Unit.INSTANCE;
                        composer2.endReplaceGroup();
                        Unit unit21 = Unit.INSTANCE;
                    }
                } else {
                    composer2.startReplaceGroup(599693683);
                }
                composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
            }
            composer2.endReplaceGroup();
            if (z || linkData == null) {
                composer2.startReplaceGroup(i6);
            } else {
                composer2.startReplaceGroup(704568927);
                ComposerKt.sourceInformation(composer2, "265@12378L69,261@12157L290");
                Modifier testTag = TestTagKt.testTag(PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM(), 0.0f, 0.0f, 13, null), str5 == null ? str13 : str5);
                LinkSimpleStyle style3 = linkData.getStyle();
                String cta = linkData.getCta();
                ComposerKt.sourceInformationMarkerStart(composer2, 1269661534, str11);
                boolean changedInstance5 = composer2.changedInstance(linkData);
                Object rememberedValue5 = composer2.rememberedValue();
                if (changedInstance5 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue5 = new Function0() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsItemKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit FundingDetailsItem$lambda$34$lambda$33$lambda$31$lambda$30$lambda$29;
                            FundingDetailsItem$lambda$34$lambda$33$lambda$31$lambda$30$lambda$29 = FundingDetailsItemKt.FundingDetailsItem$lambda$34$lambda$33$lambda$31$lambda$30$lambda$29(LinkData.this);
                            return FundingDetailsItem$lambda$34$lambda$33$lambda$31$lambda$30$lambda$29;
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue5);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                LinkSimpleKt.m12065LinkSimple64BRcE(cta, testTag, 0, null, null, style3, null, false, (Function0) rememberedValue5, composer2, 0, 220);
            }
            composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (!z) {
                composer2.startReplaceGroup(1905418093);
                String str18 = str13;
                ComposerKt.sourceInformation(composer2, str18);
                if (alertData == null) {
                    composer2.startReplaceGroup(-1061557669);
                    composer2.endReplaceGroup();
                } else {
                    composer2.startReplaceGroup(-1061557668);
                    ComposerKt.sourceInformation(composer2, "*272@12563L471");
                    String message = alertData.getMessage();
                    Modifier testTag2 = TestTagKt.testTag(Modifier.INSTANCE, str5 == null ? str18 : str5);
                    AlertStyle.Info info = AlertStyle.Info.INSTANCE;
                    if (alertData.getCta() != null) {
                        link = new AlertCta.Link(alertData.getCta(), str5 + "_alert", alertData.getOnClick());
                    } else {
                        link = null;
                    }
                    AlertKt.Alert(null, message, testTag2, info, link, false, composer2, (AlertStyle.Info.$stable << 9) | 6, 32);
                    Unit unit22 = Unit.INSTANCE;
                    composer2.endReplaceGroup();
                    Unit unit23 = Unit.INSTANCE;
                }
            } else {
                composer2.startReplaceGroup(-1074011329);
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
    public static final Unit FundingDetailsItem$lambda$34$lambda$33$lambda$31$lambda$4$lambda$2$lambda$1(TagData tagData) {
        tagData.getOnClick().invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsItem$lambda$34$lambda$33$lambda$31$lambda$4$lambda$3(TagData tagData, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C147@6094L15:FundingDetailsItem.kt#13vzuu");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1317669462, i, -1, "com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsItem.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FundingDetailsItem.kt:147)");
            }
            TextKt.m2626Text4IGK_g(tagData.getLabel(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsItem$lambda$34$lambda$33$lambda$31$lambda$16$lambda$15$lambda$12$lambda$11(TagData tagData) {
        tagData.getOnClick().invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsItem$lambda$34$lambda$33$lambda$31$lambda$16$lambda$15$lambda$13(TagData tagData, BoxScope WithText, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(WithText, "$this$WithText");
        ComposerKt.sourceInformation(composer, "C186@8269L50:FundingDetailsItem.kt#13vzuu");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-336269464, i, -1, "com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsItem.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FundingDetailsItem.kt:186)");
            }
            UniconKt.m12227UniconfWhpE4E(tagData.getIcon(), null, null, 0L, false, 0, composer, 48, 60);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsItem$lambda$34$lambda$33$lambda$31$lambda$16$lambda$15$lambda$14(TagData tagData, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C191@8502L15:FundingDetailsItem.kt#13vzuu");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-877218183, i, -1, "com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsItem.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FundingDetailsItem.kt:191)");
            }
            TextKt.m2626Text4IGK_g(tagData.getLabel(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsItem$lambda$34$lambda$33$lambda$31$lambda$28$lambda$24$lambda$23(FooterEnd footerEnd) {
        Function0<Unit> onClick = footerEnd.getOnClick();
        if (onClick != null) {
            onClick.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsItem$lambda$34$lambda$33$lambda$31$lambda$28$lambda$27$lambda$26$lambda$25(FooterEnd footerEnd) {
        Function0<Unit> onClick = footerEnd.getOnClick();
        if (onClick != null) {
            onClick.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsItem$lambda$34$lambda$33$lambda$31$lambda$30$lambda$29(LinkData linkData) {
        linkData.getOnClick().invoke();
        return Unit.INSTANCE;
    }

    private static final void FundingDetailsItemPreview_FCT(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1293966068);
        ComposerKt.sourceInformation(startRestartGroup, "C(FundingDetailsItemPreview_FCT)291@13153L327:FundingDetailsItem.kt#13vzuu");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1293966068, i, -1, "com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsItemPreview_FCT (FundingDetailsItem.kt:291)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$FundingDetailsItemKt.INSTANCE.getLambda$1022678640$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsItemKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit FundingDetailsItemPreview_FCT$lambda$36;
                    FundingDetailsItemPreview_FCT$lambda$36 = FundingDetailsItemKt.FundingDetailsItemPreview_FCT$lambda$36(i, (Composer) obj, ((Integer) obj2).intValue());
                    return FundingDetailsItemPreview_FCT$lambda$36;
                }
            });
        }
    }

    private static final void FundingDetailsItemPreview_FCT_with_Tag(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1769907128);
        ComposerKt.sourceInformation(startRestartGroup, "C(FundingDetailsItemPreview_FCT_with_Tag)307@13558L431:FundingDetailsItem.kt#13vzuu");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1769907128, i, -1, "com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsItemPreview_FCT_with_Tag (FundingDetailsItem.kt:307)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$FundingDetailsItemKt.INSTANCE.m18055getLambda$770044852$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsItemKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit FundingDetailsItemPreview_FCT_with_Tag$lambda$37;
                    FundingDetailsItemPreview_FCT_with_Tag$lambda$37 = FundingDetailsItemKt.FundingDetailsItemPreview_FCT_with_Tag$lambda$37(i, (Composer) obj, ((Integer) obj2).intValue());
                    return FundingDetailsItemPreview_FCT_with_Tag$lambda$37;
                }
            });
        }
    }

    private static final void FundingDetailsItemPreview_FCT_with_Tag_amount(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-551987971);
        ComposerKt.sourceInformation(startRestartGroup, "C(FundingDetailsItemPreview_FCT_with_Tag_amount)326@14074L463:FundingDetailsItem.kt#13vzuu");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-551987971, i, -1, "com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsItemPreview_FCT_with_Tag_amount (FundingDetailsItem.kt:326)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$FundingDetailsItemKt.INSTANCE.getLambda$1457477753$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsItemKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit FundingDetailsItemPreview_FCT_with_Tag_amount$lambda$38;
                    FundingDetailsItemPreview_FCT_with_Tag_amount$lambda$38 = FundingDetailsItemKt.FundingDetailsItemPreview_FCT_with_Tag_amount$lambda$38(i, (Composer) obj, ((Integer) obj2).intValue());
                    return FundingDetailsItemPreview_FCT_with_Tag_amount$lambda$38;
                }
            });
        }
    }

    private static final void FundingDetailsItemPreview_SIPP(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1124205349);
        ComposerKt.sourceInformation(startRestartGroup, "C(FundingDetailsItemPreview_SIPP)346@14607L524:FundingDetailsItem.kt#13vzuu");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1124205349, i, -1, "com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsItemPreview_SIPP (FundingDetailsItem.kt:346)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$FundingDetailsItemKt.INSTANCE.m18058getLambda$944181025$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsItemKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit FundingDetailsItemPreview_SIPP$lambda$39;
                    FundingDetailsItemPreview_SIPP$lambda$39 = FundingDetailsItemKt.FundingDetailsItemPreview_SIPP$lambda$39(i, (Composer) obj, ((Integer) obj2).intValue());
                    return FundingDetailsItemPreview_SIPP$lambda$39;
                }
            });
        }
    }

    private static final void FundingDetailsItemPreview_RecurringContribution(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1944262590);
        ComposerKt.sourceInformation(startRestartGroup, "C(FundingDetailsItemPreview_RecurringContribution)366@15218L528:FundingDetailsItem.kt#13vzuu");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1944262590, i, -1, "com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsItemPreview_RecurringContribution (FundingDetailsItem.kt:366)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$FundingDetailsItemKt.INSTANCE.getLambda$305540154$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsItemKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit FundingDetailsItemPreview_RecurringContribution$lambda$40;
                    FundingDetailsItemPreview_RecurringContribution$lambda$40 = FundingDetailsItemKt.FundingDetailsItemPreview_RecurringContribution$lambda$40(i, (Composer) obj, ((Integer) obj2).intValue());
                    return FundingDetailsItemPreview_RecurringContribution$lambda$40;
                }
            });
        }
    }

    private static final void FundingDetailsItemPreview_BankAccount(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1127758010);
        ComposerKt.sourceInformation(startRestartGroup, "C(FundingDetailsItemPreview_BankAccount)388@15823L398:FundingDetailsItem.kt#13vzuu");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1127758010, i, -1, "com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsItemPreview_BankAccount (FundingDetailsItem.kt:388)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$FundingDetailsItemKt.INSTANCE.m18056getLambda$779651018$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsItemKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit FundingDetailsItemPreview_BankAccount$lambda$41;
                    FundingDetailsItemPreview_BankAccount$lambda$41 = FundingDetailsItemKt.FundingDetailsItemPreview_BankAccount$lambda$41(i, (Composer) obj, ((Integer) obj2).intValue());
                    return FundingDetailsItemPreview_BankAccount$lambda$41;
                }
            });
        }
    }

    private static final void FundingDetailsItemPreview_BankAccount_Verify(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-675170454);
        ComposerKt.sourceInformation(startRestartGroup, "C(FundingDetailsItemPreview_BankAccount_Verify)407@16305L583:FundingDetailsItem.kt#13vzuu");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-675170454, i, -1, "com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsItemPreview_BankAccount_Verify (FundingDetailsItem.kt:407)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$FundingDetailsItemKt.INSTANCE.getLambda$498029678$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsItemKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit FundingDetailsItemPreview_BankAccount_Verify$lambda$42;
                    FundingDetailsItemPreview_BankAccount_Verify$lambda$42 = FundingDetailsItemKt.FundingDetailsItemPreview_BankAccount_Verify$lambda$42(i, (Composer) obj, ((Integer) obj2).intValue());
                    return FundingDetailsItemPreview_BankAccount_Verify$lambda$42;
                }
            });
        }
    }

    private static final void FundingDetailsItemPreview_Withdrawal(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(831466812);
        ComposerKt.sourceInformation(startRestartGroup, "C(FundingDetailsItemPreview_Withdrawal)430@16964L492:FundingDetailsItem.kt#13vzuu");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(831466812, i, -1, "com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsItemPreview_Withdrawal (FundingDetailsItem.kt:430)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$FundingDetailsItemKt.INSTANCE.getLambda$215748160$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsItemKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit FundingDetailsItemPreview_Withdrawal$lambda$43;
                    FundingDetailsItemPreview_Withdrawal$lambda$43 = FundingDetailsItemKt.FundingDetailsItemPreview_Withdrawal$lambda$43(i, (Composer) obj, ((Integer) obj2).intValue());
                    return FundingDetailsItemPreview_Withdrawal$lambda$43;
                }
            });
        }
    }

    private static final void FundingDetailsItemPreview_AllFields(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1066689807);
        ComposerKt.sourceInformation(startRestartGroup, "C(FundingDetailsItemPreview_AllFields)452@17531L829:FundingDetailsItem.kt#13vzuu");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1066689807, i, -1, "com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsItemPreview_AllFields (FundingDetailsItem.kt:452)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$FundingDetailsItemKt.INSTANCE.m18049getLambda$1086551699$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsItemKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit FundingDetailsItemPreview_AllFields$lambda$44;
                    FundingDetailsItemPreview_AllFields$lambda$44 = FundingDetailsItemKt.FundingDetailsItemPreview_AllFields$lambda$44(i, (Composer) obj, ((Integer) obj2).intValue());
                    return FundingDetailsItemPreview_AllFields$lambda$44;
                }
            });
        }
    }
}
