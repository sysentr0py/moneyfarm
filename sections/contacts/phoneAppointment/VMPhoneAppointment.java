package com.moneyfarm.sections.contacts.phoneAppointment;

import android.content.Context;
import android.os.Bundle;
import androidx.autofill.HintConstants;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import arrow.core.IterableKt;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.data.legacy.Country;
import com.moneyfarm.domain.KeyEnum;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.moneyfarm.domain.repository.AppointmentRepository;
import com.moneyfarm.ds.composables.AlertStyle;
import com.moneyfarm.ds.composables.ButtonSimpleStyle;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.contacts.ContactUsBookCallActivity;
import com.moneyfarm.sections.contacts.models.AppointmentSummaryUiState;
import com.moneyfarm.sections.contacts.models.CallType;
import com.moneyfarm.sections.contacts.models.CtaData;
import com.moneyfarm.sections.contacts.models.ImmediateCallbackUiState;
import com.moneyfarm.sections.contacts.models.PhoneAppointmentUiState;
import com.moneyfarm.sections.instrument.InstrumentUtils;
import com.moneyfarm.ui.models.ImageModel;
import com.moneyfarm.ui.viewmodels.VMCellPhoneAppointment;
import com.salesforce.marketingcloud.analytics.stats.b;
import io.sentry.Session;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okhttp3.internal.ws.WebSocketProtocol;
import org.apache.commons.lang3.StringUtils;

/* compiled from: VMPhoneAppointment.kt */
@Metadata(d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\bL\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0002Á\u0001B)\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010g\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110h2\u0006\u0010i\u001a\u00020jH\u0002J\t\u0010\u0082\u0001\u001a\u00020\u0017H\u0002J\n\u0010\u0083\u0001\u001a\u00030\u0084\u0001H\u0007J\b\u0010¥\u0001\u001a\u00030\u0084\u0001J\u0010\u0010¦\u0001\u001a\u00030\u0084\u00012\u0006\u0010i\u001a\u00020jJ\n\u0010§\u0001\u001a\u00030\u0084\u0001H\u0002J\u000e\u0010¨\u0001\u001a\u00030©\u0001*\u00020lH\u0002J\u0014\u0010ª\u0001\u001a\u0005\u0018\u00010«\u00012\u0006\u0010m\u001a\u00020lH\u0002J\b\u0010¬\u0001\u001a\u00030\u0084\u0001J\b\u0010\u00ad\u0001\u001a\u00030\u0084\u0001J\b\u0010®\u0001\u001a\u00030\u0084\u0001J\b\u0010¯\u0001\u001a\u00030\u0084\u0001J\b\u0010°\u0001\u001a\u00030\u0084\u0001J\u0014\u0010±\u0001\u001a\u00030\u0084\u00012\n\u0010²\u0001\u001a\u0005\u0018\u00010³\u0001J\u0012\u0010´\u0001\u001a\u00030\u0084\u00012\b\u0010r\u001a\u0004\u0018\u00010\u0011J\u0013\u0010µ\u0001\u001a\u00030\u0084\u00012\t\u0010¶\u0001\u001a\u0004\u0018\u00010\u0011J\u0013\u0010·\u0001\u001a\u00030\u0084\u00012\t\u0010¸\u0001\u001a\u0004\u0018\u00010\u0011J\b\u0010¹\u0001\u001a\u00030\u0084\u0001J\n\u0010º\u0001\u001a\u00030\u0084\u0001H\u0002J\n\u0010»\u0001\u001a\u00030\u0084\u0001H\u0002J\b\u0010¼\u0001\u001a\u00030\u0084\u0001J\b\u0010½\u0001\u001a\u00030\u0084\u0001J\u001e\u0010¾\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110¿\u00012\u0006\u0010|\u001a\u00020\u0011H\u0007J\r\u0010À\u0001\u001a\u00020\u0011*\u00020\u0011H\u0002R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\u0016\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u001a\u001a\u00020\u001b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001e\u001a\u00020\u00118FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u0013R\u001a\u0010\"\u001a\u00020\u00118FX\u0087\u0004¢\u0006\f\u0012\u0004\b#\u0010 \u001a\u0004\b$\u0010\u0013R\u001a\u0010%\u001a\u00020\u00118FX\u0087\u0004¢\u0006\f\u0012\u0004\b&\u0010 \u001a\u0004\b'\u0010\u0013R\u001a\u0010(\u001a\u00020\u00118FX\u0087\u0004¢\u0006\f\u0012\u0004\b)\u0010 \u001a\u0004\b*\u0010\u0013R\u001a\u0010+\u001a\u00020\u00118FX\u0087\u0004¢\u0006\f\u0012\u0004\b,\u0010 \u001a\u0004\b-\u0010\u0013R\u001a\u0010.\u001a\u00020\u00118FX\u0087\u0004¢\u0006\f\u0012\u0004\b/\u0010 \u001a\u0004\b0\u0010\u0013R\u001a\u00101\u001a\u00020\u00118FX\u0087\u0004¢\u0006\f\u0012\u0004\b2\u0010 \u001a\u0004\b3\u0010\u0013R\u001a\u00104\u001a\u00020\u00118FX\u0087\u0004¢\u0006\f\u0012\u0004\b5\u0010 \u001a\u0004\b6\u0010\u0013R\u001a\u00107\u001a\u00020\u00118FX\u0087\u0004¢\u0006\f\u0012\u0004\b8\u0010 \u001a\u0004\b9\u0010\u0013R\u001a\u0010:\u001a\u00020\u00118FX\u0087\u0004¢\u0006\f\u0012\u0004\b;\u0010 \u001a\u0004\b<\u0010\u0013R\u001a\u0010=\u001a\u00020\u00118FX\u0087\u0004¢\u0006\f\u0012\u0004\b>\u0010 \u001a\u0004\b?\u0010\u0013R\u001a\u0010@\u001a\u00020\u00118FX\u0087\u0004¢\u0006\f\u0012\u0004\bA\u0010 \u001a\u0004\bB\u0010\u0013R\u001a\u0010C\u001a\u00020\u00118FX\u0087\u0004¢\u0006\f\u0012\u0004\bD\u0010 \u001a\u0004\bE\u0010\u0013R\u001a\u0010F\u001a\u00020\u00118FX\u0087\u0004¢\u0006\f\u0012\u0004\bG\u0010 \u001a\u0004\bH\u0010\u0013R\u001a\u0010I\u001a\u00020\u00118FX\u0087\u0004¢\u0006\f\u0012\u0004\bJ\u0010 \u001a\u0004\bK\u0010\u0013R\u001a\u0010L\u001a\u00020\u00118FX\u0087\u0004¢\u0006\f\u0012\u0004\bM\u0010 \u001a\u0004\bN\u0010\u0013R\u0011\u0010O\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\bP\u0010\u0013R\u0011\u0010Q\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\bR\u0010\u0013R\u0011\u0010S\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\bT\u0010\u0013R\u001a\u0010U\u001a\u00020\u00118FX\u0087\u0004¢\u0006\f\u0012\u0004\bV\u0010 \u001a\u0004\bW\u0010\u0013R\u001a\u0010X\u001a\u00020\u00118FX\u0087\u0004¢\u0006\f\u0012\u0004\bY\u0010 \u001a\u0004\bZ\u0010\u0013R\u001a\u0010[\u001a\u00020\u00118FX\u0087\u0004¢\u0006\f\u0012\u0004\b\\\u0010 \u001a\u0004\b]\u0010\u0013R\u001a\u0010^\u001a\u00020\u00118FX\u0087\u0004¢\u0006\f\u0012\u0004\b_\u0010 \u001a\u0004\b`\u0010\u0013R\u001a\u0010a\u001a\u00020\u00118FX\u0087\u0004¢\u0006\f\u0012\u0004\bb\u0010 \u001a\u0004\bc\u0010\u0013R\u001a\u0010d\u001a\u00020\u00118FX\u0087\u0004¢\u0006\f\u0012\u0004\be\u0010 \u001a\u0004\bf\u0010\u0013R$\u0010m\u001a\u00020l2\u0006\u0010k\u001a\u00020l@BX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bn\u0010o\"\u0004\bp\u0010qR\u0013\u0010r\u001a\u0004\u0018\u00010\u00118F¢\u0006\u0006\u001a\u0004\bs\u0010\u0013R&\u0010t\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\bu\u0010 \u001a\u0004\bv\u0010\u0013\"\u0004\bw\u0010xR*\u0010y\u001a\u0004\u0018\u00010\u00112\b\u0010k\u001a\u0004\u0018\u00010\u00118F@BX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bz\u0010\u0013\"\u0004\b{\u0010xR*\u0010|\u001a\u0004\u0018\u00010\u00112\b\u0010k\u001a\u0004\u0018\u00010\u00118F@BX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b}\u0010\u0013\"\u0004\b~\u0010xR\u001c\u0010\u007f\u001a\u00020\u00118FX\u0087\u0004¢\u0006\u000e\u0012\u0005\b\u0080\u0001\u0010 \u001a\u0005\b\u0081\u0001\u0010\u0013R/\u0010\u0085\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030\u0088\u00010\u0087\u00010\u0086\u00018\u0006X\u0087\u0004¢\u0006\u0011\n\u0000\u0012\u0005\b\u0089\u0001\u0010 \u001a\u0006\b\u008a\u0001\u0010\u008b\u0001R#\u0010\u008c\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030\u0088\u00010\u0087\u00010\u008d\u0001¢\u0006\n\n\u0000\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001R\u001e\u0010\u0090\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030\u0084\u00010\u0087\u00010\u0086\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010\u0091\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030\u0084\u00010\u0087\u00010\u008d\u0001¢\u0006\n\n\u0000\u001a\u0006\b\u0092\u0001\u0010\u008f\u0001R\u001e\u0010\u0093\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030\u0084\u00010\u0087\u00010\u0086\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010\u0094\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030\u0084\u00010\u0087\u00010\u008d\u0001¢\u0006\n\n\u0000\u001a\u0006\b\u0095\u0001\u0010\u008f\u0001R\u0017\u0010\u0096\u0001\u001a\n\u0012\u0005\u0012\u00030\u0098\u00010\u0097\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0099\u0001\u001a\n\u0012\u0005\u0012\u00030\u0098\u00010\u009a\u0001¢\u0006\n\n\u0000\u001a\u0006\b\u009b\u0001\u0010\u009c\u0001R\u0017\u0010\u009d\u0001\u001a\n\u0012\u0005\u0012\u00030\u009e\u00010\u0086\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u009f\u0001\u001a\n\u0012\u0005\u0012\u00030\u009e\u00010\u008d\u0001¢\u0006\n\n\u0000\u001a\u0006\b \u0001\u0010\u008f\u0001R\u0017\u0010¡\u0001\u001a\n\u0012\u0005\u0012\u00030¢\u00010\u0097\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010£\u0001\u001a\n\u0012\u0005\u0012\u00030¢\u00010\u009a\u0001¢\u0006\n\n\u0000\u001a\u0006\b¤\u0001\u0010\u009c\u0001¨\u0006Â\u0001"}, d2 = {"Lcom/moneyfarm/sections/contacts/phoneAppointment/VMPhoneAppointment;", "Landroidx/lifecycle/ViewModel;", "arguments", "Landroid/os/Bundle;", "datamanager", "Lcom/moneyfarm/core/Datamanager;", "userDataSource", "Lcom/moneyfarm/domain/datasource/UserDataSource;", "appointmentRepository", "Lcom/moneyfarm/domain/repository/AppointmentRepository;", "<init>", "(Landroid/os/Bundle;Lcom/moneyfarm/core/Datamanager;Lcom/moneyfarm/domain/datasource/UserDataSource;Lcom/moneyfarm/domain/repository/AppointmentRepository;)V", "getDatamanager", "()Lcom/moneyfarm/core/Datamanager;", "getUserDataSource", "()Lcom/moneyfarm/domain/datasource/UserDataSource;", "appointmentCategory", "", "getAppointmentCategory", "()Ljava/lang/String;", "appointmentReason", "getAppointmentReason", "forceEdit", "", "getForceEdit", "()Z", "cellVM", "Lcom/moneyfarm/ui/viewmodels/VMCellPhoneAppointment;", "getCellVM", "()Lcom/moneyfarm/ui/viewmodels/VMCellPhoneAppointment;", "appointmentTypeBookAppointment", "getAppointmentTypeBookAppointment$annotations", "()V", "getAppointmentTypeBookAppointment", "appointmentTypeImmediateCallback", "getAppointmentTypeImmediateCallback$annotations", "getAppointmentTypeImmediateCallback", "typeHeader", "getTypeHeader$annotations", "getTypeHeader", "typePhone", "getTypePhone$annotations", "getTypePhone", "typeVideo", "getTypeVideo$annotations", "getTypeVideo", "typeVideoBookDescription", "getTypeVideoBookDescription$annotations", "getTypeVideoBookDescription", "phoneNumberHeader", "getPhoneNumberHeader$annotations", "getPhoneNumberHeader", "immediateCallbackDescription", "getImmediateCallbackDescription$annotations", "getImmediateCallbackDescription", "immediateCallbackRequestedLabel", "getImmediateCallbackRequestedLabel$annotations", "getImmediateCallbackRequestedLabel", "immediateCallbackRequestedCta", "getImmediateCallbackRequestedCta$annotations", "getImmediateCallbackRequestedCta", "ctaLabelBook", "getCtaLabelBook$annotations", "getCtaLabelBook", "summaryTitle", "getSummaryTitle$annotations", "getSummaryTitle", "summarySubtitle", "getSummarySubtitle$annotations", "getSummarySubtitle", "summaryRecapTitle", "getSummaryRecapTitle$annotations", "getSummaryRecapTitle", "summaryRecapCtaEdit", "getSummaryRecapCtaEdit$annotations", "getSummaryRecapCtaEdit", "summaryRecapCtaDelete", "getSummaryRecapCtaDelete$annotations", "getSummaryRecapCtaDelete", "summaryRecapAlertDeleteTitle", "getSummaryRecapAlertDeleteTitle", "summaryRecapAlertDeleteCtaConfirm", "getSummaryRecapAlertDeleteCtaConfirm", "summaryRecapAlertDeleteCtaCancel", "getSummaryRecapAlertDeleteCtaCancel", "summaryWhenText", "getSummaryWhenText$annotations", "getSummaryWhenText", "summaryTypeVideo", "getSummaryTypeVideo$annotations", "getSummaryTypeVideo", "summaryInfoCtaOpen", "getSummaryInfoCtaOpen$annotations", "getSummaryInfoCtaOpen", "summaryInfoCtaClose", "getSummaryInfoCtaClose$annotations", "getSummaryInfoCtaClose", "summaryInfoMarkdown", "getSummaryInfoMarkdown$annotations", "getSummaryInfoMarkdown", "summaryCtaClose", "getSummaryCtaClose$annotations", "getSummaryCtaClose", "avatarImageUrls", "", "context", "Landroid/content/Context;", "value", "Lcom/moneyfarm/sections/contacts/phoneAppointment/VMPhoneAppointment$AppointmentType;", "type", "getType", "()Lcom/moneyfarm/sections/contacts/phoneAppointment/VMPhoneAppointment$AppointmentType;", "setType", "(Lcom/moneyfarm/sections/contacts/phoneAppointment/VMPhoneAppointment$AppointmentType;)V", "slot", "getSlot", "appointmentId", "getAppointmentId$annotations", "getAppointmentId", "setAppointmentId", "(Ljava/lang/String;)V", "countryPrefix", "getCountryPrefix", "setCountryPrefix", HintConstants.AUTOFILL_HINT_PHONE_NUMBER, "getPhoneNumber", "setPhoneNumber", "fullPhoneNumber", "getFullPhoneNumber$annotations", "getFullPhoneNumber", "isPhoneNumberValid", "validate", "", "fetchAppointmentsChannel", "Lkotlinx/coroutines/channels/Channel;", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "", "getFetchAppointmentsChannel$annotations", "getFetchAppointmentsChannel", "()Lkotlinx/coroutines/channels/Channel;", "fetchAppointmentsFlow", "Lkotlinx/coroutines/flow/Flow;", "getFetchAppointmentsFlow", "()Lkotlinx/coroutines/flow/Flow;", "bookAppointmentChannel", "bookAppointmentFlow", "getBookAppointmentFlow", "deleteAppointmentChannel", "deleteAppointmentFlow", "getDeleteAppointmentFlow", "_uiStateFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/moneyfarm/sections/contacts/models/PhoneAppointmentUiState;", "uiStateFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getUiStateFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "immediateCallbackUiStateChannel", "Lcom/moneyfarm/sections/contacts/models/ImmediateCallbackUiState;", "immediateCallbackUiStateFlow", "getImmediateCallbackUiStateFlow", "_summaryUiStateFlow", "Lcom/moneyfarm/sections/contacts/models/AppointmentSummaryUiState;", "summaryUiStateFlow", "getSummaryUiStateFlow", "fetchAppointments", Session.JsonKeys.INIT, "updateSummary", "toStateModel", "Lcom/moneyfarm/sections/contacts/models/CallType;", "getAlertData", "Lcom/moneyfarm/sections/contacts/models/PhoneAppointmentUiState$AlertData;", "onErrorShown", "onBookAppointmentSelected", "onImmediateCallbackSelected", "onPhoneCall", "onVideoCall", "onDaySelected", "day", "Lcom/moneyfarm/ui/viewmodels/VMCellPhoneAppointment$DayEntry;", "onSlotSelected", "onSetCountryPrefix", "prefix", "onSetPhoneNumber", "number", "bookAppointment", "onBookAppointment", "onImmediateCallback", "editAppointment", "deleteAppointment", "getAppointmentPhoneNumber", "Lkotlin/Pair;", "cleanPhoneNumber", "AppointmentType", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class VMPhoneAppointment extends ViewModel {
    public static final int $stable = 8;
    private final MutableStateFlow<AppointmentSummaryUiState> _summaryUiStateFlow;
    private final MutableStateFlow<PhoneAppointmentUiState> _uiStateFlow;
    private final String appointmentCategory;
    private String appointmentId;
    private final String appointmentReason;
    private final AppointmentRepository appointmentRepository;
    private final Channel<LiveDataResult<Unit>> bookAppointmentChannel;
    private final Flow<LiveDataResult<Unit>> bookAppointmentFlow;
    private final VMCellPhoneAppointment cellVM;
    private String countryPrefix;
    private final Datamanager datamanager;
    private final Channel<LiveDataResult<Unit>> deleteAppointmentChannel;
    private final Flow<LiveDataResult<Unit>> deleteAppointmentFlow;
    private final Channel<LiveDataResult<Integer>> fetchAppointmentsChannel;
    private final Flow<LiveDataResult<Integer>> fetchAppointmentsFlow;
    private final boolean forceEdit;
    private final Channel<ImmediateCallbackUiState> immediateCallbackUiStateChannel;
    private final Flow<ImmediateCallbackUiState> immediateCallbackUiStateFlow;
    private String phoneNumber;
    private final StateFlow<AppointmentSummaryUiState> summaryUiStateFlow;
    private AppointmentType type;
    private final StateFlow<PhoneAppointmentUiState> uiStateFlow;
    private final UserDataSource userDataSource;

    /* compiled from: VMPhoneAppointment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[AppointmentType.values().length];
            try {
                iArr[AppointmentType.Phone.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AppointmentType.Video.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[PhoneAppointmentUiState.AppointmentType.values().length];
            try {
                iArr2[PhoneAppointmentUiState.AppointmentType.ImmediateCallback.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[PhoneAppointmentUiState.AppointmentType.BookAppointment.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public static /* synthetic */ void getAppointmentId$annotations() {
    }

    public static /* synthetic */ void getAppointmentTypeBookAppointment$annotations() {
    }

    public static /* synthetic */ void getAppointmentTypeImmediateCallback$annotations() {
    }

    public static /* synthetic */ void getCtaLabelBook$annotations() {
    }

    public static /* synthetic */ void getFetchAppointmentsChannel$annotations() {
    }

    public static /* synthetic */ void getFullPhoneNumber$annotations() {
    }

    public static /* synthetic */ void getImmediateCallbackDescription$annotations() {
    }

    public static /* synthetic */ void getImmediateCallbackRequestedCta$annotations() {
    }

    public static /* synthetic */ void getImmediateCallbackRequestedLabel$annotations() {
    }

    public static /* synthetic */ void getPhoneNumberHeader$annotations() {
    }

    public static /* synthetic */ void getSummaryCtaClose$annotations() {
    }

    public static /* synthetic */ void getSummaryInfoCtaClose$annotations() {
    }

    public static /* synthetic */ void getSummaryInfoCtaOpen$annotations() {
    }

    public static /* synthetic */ void getSummaryInfoMarkdown$annotations() {
    }

    public static /* synthetic */ void getSummaryRecapCtaDelete$annotations() {
    }

    public static /* synthetic */ void getSummaryRecapCtaEdit$annotations() {
    }

    public static /* synthetic */ void getSummaryRecapTitle$annotations() {
    }

    public static /* synthetic */ void getSummarySubtitle$annotations() {
    }

    public static /* synthetic */ void getSummaryTitle$annotations() {
    }

    public static /* synthetic */ void getSummaryTypeVideo$annotations() {
    }

    public static /* synthetic */ void getSummaryWhenText$annotations() {
    }

    public static /* synthetic */ void getTypeHeader$annotations() {
    }

    public static /* synthetic */ void getTypePhone$annotations() {
    }

    public static /* synthetic */ void getTypeVideo$annotations() {
    }

    public static /* synthetic */ void getTypeVideoBookDescription$annotations() {
    }

    public VMPhoneAppointment(Bundle bundle, Datamanager datamanager, UserDataSource userDataSource, AppointmentRepository appointmentRepository) {
        String string;
        Intrinsics.checkNotNullParameter(datamanager, "datamanager");
        Intrinsics.checkNotNullParameter(userDataSource, "userDataSource");
        Intrinsics.checkNotNullParameter(appointmentRepository, "appointmentRepository");
        this.datamanager = datamanager;
        this.userDataSource = userDataSource;
        this.appointmentRepository = appointmentRepository;
        if (bundle == null || (string = bundle.getString(ContactUsBookCallActivity.EXTRA_APPOINTMENT_CATEGORY)) == null) {
            throw new IllegalArgumentException("EXTRA_APPOINTMENT_CATEGORY argument cannot be null");
        }
        this.appointmentCategory = string;
        String string2 = bundle.getString(ContactUsBookCallActivity.EXTRA_APPOINTMENT_REASON);
        this.appointmentReason = string2 == null ? "" : string2;
        this.forceEdit = bundle.getBoolean(ContactUsBookCallActivity.EXTRA_FORCE_EDIT);
        VMCellPhoneAppointment vMCellPhoneAppointment = new VMCellPhoneAppointment(appointmentRepository, ViewModelKt.getViewModelScope(this));
        vMCellPhoneAppointment.onCategorySelected(string);
        this.cellVM = vMCellPhoneAppointment;
        this.type = AppointmentType.Phone;
        Channel<LiveDataResult<Integer>> Channel$default = ChannelKt.Channel$default(0, null, null, 6, null);
        this.fetchAppointmentsChannel = Channel$default;
        this.fetchAppointmentsFlow = FlowKt.receiveAsFlow(Channel$default);
        Channel<LiveDataResult<Unit>> Channel$default2 = ChannelKt.Channel$default(0, null, null, 6, null);
        this.bookAppointmentChannel = Channel$default2;
        this.bookAppointmentFlow = FlowKt.receiveAsFlow(Channel$default2);
        Channel<LiveDataResult<Unit>> Channel$default3 = ChannelKt.Channel$default(0, null, null, 6, null);
        this.deleteAppointmentChannel = Channel$default3;
        this.deleteAppointmentFlow = FlowKt.receiveAsFlow(Channel$default3);
        MutableStateFlow<PhoneAppointmentUiState> MutableStateFlow = StateFlowKt.MutableStateFlow(new PhoneAppointmentUiState(null, null, CollectionsKt.emptyList(), getPhoneNumberHeader(), new CtaData(getCtaLabelBook(), ButtonSimpleStyle.Primary.INSTANCE, false), false, false));
        this._uiStateFlow = MutableStateFlow;
        this.uiStateFlow = FlowKt.asStateFlow(MutableStateFlow);
        Channel<ImmediateCallbackUiState> Channel$default4 = ChannelKt.Channel$default(0, null, null, 6, null);
        this.immediateCallbackUiStateChannel = Channel$default4;
        this.immediateCallbackUiStateFlow = FlowKt.receiveAsFlow(Channel$default4);
        MutableStateFlow<AppointmentSummaryUiState> MutableStateFlow2 = StateFlowKt.MutableStateFlow(new AppointmentSummaryUiState(getSummaryTitle(), getSummarySubtitle(), PhoneAppointmentUtilsKt.getAppointmentRecapCardUiState(), getSummaryInfoMarkdown(), getSummaryInfoCtaOpen(), getSummaryInfoCtaClose(), new CtaData(getSummaryCtaClose(), ButtonSimpleStyle.Secondary.INSTANCE, true)));
        this._summaryUiStateFlow = MutableStateFlow2;
        this.summaryUiStateFlow = FlowKt.asStateFlow(MutableStateFlow2);
    }

    public final Datamanager getDatamanager() {
        return this.datamanager;
    }

    public final UserDataSource getUserDataSource() {
        return this.userDataSource;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: VMPhoneAppointment.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/sections/contacts/phoneAppointment/VMPhoneAppointment$AppointmentType;", "Lcom/moneyfarm/domain/KeyEnum;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "Phone", "Video", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class AppointmentType implements KeyEnum {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ AppointmentType[] $VALUES;
        public static final AppointmentType Phone = new AppointmentType("Phone", 0, HintConstants.AUTOFILL_HINT_PHONE);
        public static final AppointmentType Video = new AppointmentType("Video", 1, "video");
        private final String key;

        private static final /* synthetic */ AppointmentType[] $values() {
            return new AppointmentType[]{Phone, Video};
        }

        public static EnumEntries<AppointmentType> getEntries() {
            return $ENTRIES;
        }

        public static AppointmentType valueOf(String str) {
            return (AppointmentType) Enum.valueOf(AppointmentType.class, str);
        }

        public static AppointmentType[] values() {
            return (AppointmentType[]) $VALUES.clone();
        }

        private AppointmentType(String str, int i, String str2) {
            this.key = str2;
        }

        @Override // com.moneyfarm.domain.KeyEnum
        public String getKey() {
            return this.key;
        }

        static {
            AppointmentType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    public final String getAppointmentCategory() {
        return this.appointmentCategory;
    }

    public final String getAppointmentReason() {
        return this.appointmentReason;
    }

    public final boolean getForceEdit() {
        return this.forceEdit;
    }

    public final VMCellPhoneAppointment getCellVM() {
        return this.cellVM;
    }

    public final String getAppointmentTypeBookAppointment() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14846getPhoneAppointmentBookTitleJxLJQgU(), new MfSParam[0]);
    }

    public final String getAppointmentTypeImmediateCallback() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14860getPhoneAppointmentImmediateTitleJxLJQgU(), new MfSParam[0]);
    }

    public final String getTypeHeader() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14848getPhoneAppointmentCallTypeTitleJxLJQgU(), new MfSParam[0]);
    }

    public final String getTypePhone() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14847getPhoneAppointmentCallTypePhoneJxLJQgU(), new MfSParam[0]);
    }

    public final String getTypeVideo() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14849getPhoneAppointmentCallTypeVideoJxLJQgU(), new MfSParam[0]);
    }

    public final String getTypeVideoBookDescription() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14882getPhoneAppointmentVideoBookDescriptionJxLJQgU(), new MfSParam[0]);
    }

    public final String getPhoneNumberHeader() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14861getPhoneAppointmentProvidePhoneNumberTitleJxLJQgU(), new MfSParam[0]);
    }

    public final String getImmediateCallbackDescription() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14858getPhoneAppointmentImmediateDescriptionJxLJQgU(), new MfSParam[0]);
    }

    public final String getImmediateCallbackRequestedLabel() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14859getPhoneAppointmentImmediateRequestedJxLJQgU(), new MfSParam[0]);
    }

    public final String getImmediateCallbackRequestedCta() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13898getGenericCtaCloseJxLJQgU(), new MfSParam[0]);
    }

    public final String getCtaLabelBook() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14853getPhoneAppointmentCtaBookJxLJQgU(), new MfSParam[0]);
    }

    public final String getSummaryTitle() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14877getPhoneAppointmentSummaryTitleJxLJQgU(), new MfSParam[0]);
    }

    public final String getSummarySubtitle() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14876getPhoneAppointmentSummarySubtitleJxLJQgU(), new MfSParam[0]);
    }

    public final String getSummaryRecapTitle() {
        return PhoneAppointmentUtilsKt.getAppointmentRecapTitle();
    }

    public final String getSummaryRecapCtaEdit() {
        return PhoneAppointmentUtilsKt.getAppointmentRecapCtaEdit();
    }

    public final String getSummaryRecapCtaDelete() {
        return PhoneAppointmentUtilsKt.getAppointmentRecapCtaDelete();
    }

    public final String getSummaryRecapAlertDeleteTitle() {
        return PhoneAppointmentUtilsKt.getAppointmentRecapAlertDeleteTitle();
    }

    public final String getSummaryRecapAlertDeleteCtaConfirm() {
        return PhoneAppointmentUtilsKt.getAppointmentRecapAlertDeleteCtaConfirm();
    }

    public final String getSummaryRecapAlertDeleteCtaCancel() {
        return PhoneAppointmentUtilsKt.getAppointmentRecapAlertDeleteCtaCancel();
    }

    public final String getSummaryWhenText() {
        return PhoneAppointmentUtilsKt.getWhenText(getSlot());
    }

    public final String getSummaryTypeVideo() {
        return PhoneAppointmentUtilsKt.getAppointmentTypeVideo();
    }

    public final String getSummaryInfoCtaOpen() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14873getPhoneAppointmentSummaryInfoCtaOpenJxLJQgU(), new MfSParam[0]);
    }

    public final String getSummaryInfoCtaClose() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14872getPhoneAppointmentSummaryInfoCtaCloseJxLJQgU(), new MfSParam[0]);
    }

    public final String getSummaryInfoMarkdown() {
        String m14874getPhoneAppointmentSummaryInfoPhoneMarkdownJxLJQgU;
        MfS.Companion companion = MfS.INSTANCE;
        int i = WhenMappings.$EnumSwitchMapping$0[this.type.ordinal()];
        if (i == 1) {
            m14874getPhoneAppointmentSummaryInfoPhoneMarkdownJxLJQgU = MfSSmithersKey.INSTANCE.m14874getPhoneAppointmentSummaryInfoPhoneMarkdownJxLJQgU();
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            m14874getPhoneAppointmentSummaryInfoPhoneMarkdownJxLJQgU = MfSSmithersKey.INSTANCE.m14875getPhoneAppointmentSummaryInfoVideoMarkdownJxLJQgU();
        }
        return companion.m12700smithersCeaDx_A(m14874getPhoneAppointmentSummaryInfoPhoneMarkdownJxLJQgU, new MfSParam[0]);
    }

    public final String getSummaryCtaClose() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13898getGenericCtaCloseJxLJQgU(), new MfSParam[0]);
    }

    private final List<String> avatarImageUrls(Context context) {
        return CollectionsKt.listOf((Object[]) new String[]{ImageModel.INSTANCE.m21345cdnImage3PEb7I8(context, MfSSmithersKey.INSTANCE.m12988getAdvisorsAvatar1ImagePathJxLJQgU()), ImageModel.INSTANCE.m21345cdnImage3PEb7I8(context, MfSSmithersKey.INSTANCE.m12989getAdvisorsAvatar2ImagePathJxLJQgU()), ImageModel.INSTANCE.m21345cdnImage3PEb7I8(context, MfSSmithersKey.INSTANCE.m12990getAdvisorsAvatar3ImagePathJxLJQgU())});
    }

    public final AppointmentType getType() {
        return this.type;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setType(AppointmentType appointmentType) {
        PhoneAppointmentUiState value;
        PhoneAppointmentUiState phoneAppointmentUiState;
        PhoneAppointmentUiState.CallTypeData callType;
        this.type = appointmentType;
        MutableStateFlow<PhoneAppointmentUiState> mutableStateFlow = this._uiStateFlow;
        do {
            value = mutableStateFlow.getValue();
            phoneAppointmentUiState = value;
            callType = phoneAppointmentUiState.getCallType();
        } while (!mutableStateFlow.compareAndSet(value, PhoneAppointmentUiState.copy$default(phoneAppointmentUiState, null, callType != null ? PhoneAppointmentUiState.CallTypeData.copy$default(callType, null, null, null, null, null, toStateModel(appointmentType), getAlertData(appointmentType), 31, null) : null, null, null, null, false, false, 125, null)));
        validate();
    }

    public final String getSlot() {
        return this.cellVM.getSlot();
    }

    public final String getAppointmentId() {
        return this.appointmentId;
    }

    public final void setAppointmentId(String str) {
        this.appointmentId = str;
    }

    public final String getCountryPrefix() {
        List<String> phonePrefixes;
        UserEntity.Contacts contacts;
        String phoneNumber;
        List split$default;
        String str = this.countryPrefix;
        if (str == null) {
            UserEntity cachedUser = this.userDataSource.cachedUser();
            if (cachedUser == null || (contacts = cachedUser.getContacts()) == null || (phoneNumber = contacts.getPhoneNumber()) == null || (split$default = StringsKt.split$default((CharSequence) phoneNumber, new String[]{StringUtils.SPACE}, false, 0, 6, (Object) null)) == null || (str = (String) CollectionsKt.firstOrNull(split$default)) == null) {
                Country first = this.datamanager.getCountries().getFirst();
                str = (first == null || (phonePrefixes = first.getPhonePrefixes()) == null) ? null : (String) CollectionsKt.firstOrNull((List) phonePrefixes);
            }
            this.countryPrefix = str;
        }
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setCountryPrefix(String str) {
        this.countryPrefix = str;
        validate();
    }

    public final String getPhoneNumber() {
        UserEntity.Contacts contacts;
        String phoneNumber;
        List split$default;
        String str = this.phoneNumber;
        if (str == null) {
            UserEntity cachedUser = this.userDataSource.cachedUser();
            str = (cachedUser == null || (contacts = cachedUser.getContacts()) == null || (phoneNumber = contacts.getPhoneNumber()) == null || (split$default = StringsKt.split$default((CharSequence) phoneNumber, new String[]{StringUtils.SPACE}, false, 0, 6, (Object) null)) == null) ? null : (String) CollectionsKt.getOrNull(split$default, 1);
            this.phoneNumber = str;
        }
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setPhoneNumber(String str) {
        this.phoneNumber = str;
        validate();
    }

    public final String getFullPhoneNumber() {
        String countryPrefix = getCountryPrefix();
        return (countryPrefix != null ? cleanPhoneNumber(countryPrefix) : null) + getPhoneNumber();
    }

    private final boolean isPhoneNumberValid() {
        String phoneNumber = getPhoneNumber();
        return phoneNumber != null && phoneNumber.length() > 0 && MfStringUtils.INSTANCE.isValidPhoneNumber(getPhoneNumber());
    }

    public final void validate() {
        PhoneAppointmentUiState value;
        PhoneAppointmentUiState phoneAppointmentUiState;
        CtaData cta;
        boolean z;
        MutableStateFlow<PhoneAppointmentUiState> mutableStateFlow = this._uiStateFlow;
        do {
            value = mutableStateFlow.getValue();
            phoneAppointmentUiState = value;
            cta = phoneAppointmentUiState.getCta();
            PhoneAppointmentUiState.AppointmentTypeData appointmentType = this.uiStateFlow.getValue().getAppointmentType();
            PhoneAppointmentUiState.AppointmentType selectedType = appointmentType != null ? appointmentType.getSelectedType() : null;
            int i = selectedType == null ? -1 : WhenMappings.$EnumSwitchMapping$1[selectedType.ordinal()];
            z = true;
            if (i != -1) {
                if (i == 1) {
                    z = isPhoneNumberValid();
                } else if (i != 2) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            if (!isPhoneNumberValid() || getSlot() == null) {
                z = false;
            }
        } while (!mutableStateFlow.compareAndSet(value, PhoneAppointmentUiState.copy$default(phoneAppointmentUiState, null, null, null, null, CtaData.copy$default(cta, null, null, z, 3, null), false, false, b.o, null)));
    }

    public final Channel<LiveDataResult<Integer>> getFetchAppointmentsChannel() {
        return this.fetchAppointmentsChannel;
    }

    public final Flow<LiveDataResult<Integer>> getFetchAppointmentsFlow() {
        return this.fetchAppointmentsFlow;
    }

    public final Flow<LiveDataResult<Unit>> getBookAppointmentFlow() {
        return this.bookAppointmentFlow;
    }

    public final Flow<LiveDataResult<Unit>> getDeleteAppointmentFlow() {
        return this.deleteAppointmentFlow;
    }

    public final StateFlow<PhoneAppointmentUiState> getUiStateFlow() {
        return this.uiStateFlow;
    }

    public final Flow<ImmediateCallbackUiState> getImmediateCallbackUiStateFlow() {
        return this.immediateCallbackUiStateFlow;
    }

    public final StateFlow<AppointmentSummaryUiState> getSummaryUiStateFlow() {
        return this.summaryUiStateFlow;
    }

    public final void fetchAppointments() {
        this.fetchAppointmentsChannel.mo9388trySendJP2dKIU(new LiveDataResult.Loading(false, null, 3, null));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new VMPhoneAppointment$fetchAppointments$1(this, null), 3, null);
    }

    public final void init(Context context) {
        PhoneAppointmentUiState value;
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.uiStateFlow.getValue().getAvatarImageUrls().isEmpty()) {
            MutableStateFlow<PhoneAppointmentUiState> mutableStateFlow = this._uiStateFlow;
            do {
                value = mutableStateFlow.getValue();
            } while (!mutableStateFlow.compareAndSet(value, PhoneAppointmentUiState.copy$default(value, null, null, avatarImageUrls(context), null, null, true, false, 91, null)));
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new VMPhoneAppointment$init$2(this, null), 3, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateSummary() {
        AppointmentSummaryUiState value;
        AppointmentSummaryUiState appointmentSummaryUiState;
        MutableStateFlow<AppointmentSummaryUiState> mutableStateFlow = this._summaryUiStateFlow;
        do {
            value = mutableStateFlow.getValue();
            appointmentSummaryUiState = value;
        } while (!mutableStateFlow.compareAndSet(value, AppointmentSummaryUiState.copy$default(appointmentSummaryUiState, null, null, PhoneAppointmentUtilsKt.edit(appointmentSummaryUiState.getRecapState(), toStateModel(this.type), getFullPhoneNumber(), getSlot()), getSummaryInfoMarkdown(), null, null, null, 115, null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CallType toStateModel(AppointmentType appointmentType) {
        int i = WhenMappings.$EnumSwitchMapping$0[appointmentType.ordinal()];
        if (i == 1) {
            return CallType.Phone;
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        return CallType.Video;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PhoneAppointmentUiState.AlertData getAlertData(AppointmentType type) {
        PhoneAppointmentUiState.AlertData alertData = new PhoneAppointmentUiState.AlertData(null, getTypeVideoBookDescription(), AlertStyle.Info.INSTANCE, 1, null);
        if (type == AppointmentType.Video) {
            return alertData;
        }
        return null;
    }

    public final void onErrorShown() {
        PhoneAppointmentUiState value;
        MutableStateFlow<PhoneAppointmentUiState> mutableStateFlow = this._uiStateFlow;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, PhoneAppointmentUiState.copy$default(value, null, null, null, null, null, false, false, 63, null)));
    }

    public final void onBookAppointmentSelected() {
        PhoneAppointmentUiState value;
        PhoneAppointmentUiState phoneAppointmentUiState;
        PhoneAppointmentUiState.AppointmentTypeData appointmentType;
        MutableStateFlow<PhoneAppointmentUiState> mutableStateFlow = this._uiStateFlow;
        do {
            value = mutableStateFlow.getValue();
            phoneAppointmentUiState = value;
            appointmentType = phoneAppointmentUiState.getAppointmentType();
        } while (!mutableStateFlow.compareAndSet(value, PhoneAppointmentUiState.copy$default(phoneAppointmentUiState, appointmentType != null ? PhoneAppointmentUiState.AppointmentTypeData.copy$default(appointmentType, null, null, null, PhoneAppointmentUiState.AppointmentType.BookAppointment, 7, null) : null, null, null, null, null, false, false, WebSocketProtocol.PAYLOAD_SHORT, null)));
        validate();
    }

    public final void onImmediateCallbackSelected() {
        PhoneAppointmentUiState value;
        PhoneAppointmentUiState phoneAppointmentUiState;
        PhoneAppointmentUiState.AppointmentTypeData appointmentType;
        MutableStateFlow<PhoneAppointmentUiState> mutableStateFlow = this._uiStateFlow;
        do {
            value = mutableStateFlow.getValue();
            phoneAppointmentUiState = value;
            appointmentType = phoneAppointmentUiState.getAppointmentType();
        } while (!mutableStateFlow.compareAndSet(value, PhoneAppointmentUiState.copy$default(phoneAppointmentUiState, appointmentType != null ? PhoneAppointmentUiState.AppointmentTypeData.copy$default(appointmentType, null, null, null, PhoneAppointmentUiState.AppointmentType.ImmediateCallback, 7, null) : null, null, null, null, null, false, false, WebSocketProtocol.PAYLOAD_SHORT, null)));
        validate();
    }

    public final void onPhoneCall() {
        setType(AppointmentType.Phone);
    }

    public final void onVideoCall() {
        setType(AppointmentType.Video);
    }

    public final void onDaySelected(VMCellPhoneAppointment.DayEntry day) {
        List<String> slots;
        this.cellVM.onDaySelected(day);
        onSlotSelected((day == null || (slots = day.getSlots()) == null) ? null : (String) CollectionsKt.firstOrNull((List) slots));
    }

    public final void onSlotSelected(String slot) {
        this.cellVM.onSlotSelected(slot);
        validate();
    }

    public final void onSetCountryPrefix(String prefix) {
        setCountryPrefix(prefix);
    }

    public final void onSetPhoneNumber(String number) {
        setPhoneNumber(number);
    }

    public final void bookAppointment() {
        PhoneAppointmentUiState.AppointmentTypeData appointmentType = this.uiStateFlow.getValue().getAppointmentType();
        PhoneAppointmentUiState.AppointmentType selectedType = appointmentType != null ? appointmentType.getSelectedType() : null;
        int i = selectedType == null ? -1 : WhenMappings.$EnumSwitchMapping$1[selectedType.ordinal()];
        if (i != -1) {
            if (i == 1) {
                onImmediateCallback();
                return;
            } else if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
        }
        onBookAppointment();
    }

    private final void onBookAppointment() {
        String slot = getSlot();
        if (slot == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new VMPhoneAppointment$onBookAppointment$1(this, slot, null), 3, null);
        updateSummary();
    }

    private final void onImmediateCallback() {
        PhoneAppointmentUiState value;
        MutableStateFlow<PhoneAppointmentUiState> mutableStateFlow = this._uiStateFlow;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, PhoneAppointmentUiState.copy$default(value, null, null, null, null, null, true, false, 95, null)));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new VMPhoneAppointment$onImmediateCallback$2(this, null), 3, null);
    }

    public final void editAppointment() {
        onDaySelected(null);
        this.cellVM.resetWeeks();
    }

    public final void deleteAppointment() {
        String str = this.appointmentId;
        if (str == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new VMPhoneAppointment$deleteAppointment$1(this, str, null), 3, null);
    }

    public final Pair<String, String> getAppointmentPhoneNumber(String phoneNumber) {
        ArrayList arrayList;
        List<String> phonePrefixes;
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        String cleanPhoneNumber = cleanPhoneNumber(phoneNumber);
        Pair<Country, List<Country>> countries = this.datamanager.getCountries();
        List plus = CollectionsKt.plus((Collection<? extends Country>) countries.getSecond(), countries.getFirst());
        ArrayList arrayList2 = new ArrayList();
        Iterator it = plus.iterator();
        while (true) {
            arrayList = null;
            if (!it.hasNext()) {
                break;
            }
            Country country = (Country) it.next();
            if (country != null && (phonePrefixes = country.getPhonePrefixes()) != null) {
                ArrayList arrayList3 = new ArrayList();
                for (Object obj : phonePrefixes) {
                    if (StringsKt.startsWith$default(cleanPhoneNumber, cleanPhoneNumber((String) obj), false, 2, (Object) null)) {
                        arrayList3.add(obj);
                    }
                }
                arrayList = arrayList3;
            }
            if (arrayList != null) {
                arrayList2.add(arrayList);
            }
        }
        Iterator it2 = IterableKt.flatten(arrayList2).iterator();
        if (it2.hasNext()) {
            arrayList = it2.next();
            if (it2.hasNext()) {
                int length = ((String) arrayList).length();
                do {
                    Object next = it2.next();
                    int length2 = ((String) next).length();
                    if (length < length2) {
                        arrayList = next;
                        length = length2;
                    }
                } while (it2.hasNext());
            }
        }
        String str = (String) arrayList;
        if (str == null) {
            str = "";
        }
        return new Pair<>(str, StringsKt.removePrefix(cleanPhoneNumber, (CharSequence) cleanPhoneNumber(str)));
    }

    private final String cleanPhoneNumber(String str) {
        return StringsKt.replace$default(StringsKt.replace$default(str, StringUtils.SPACE, "", false, 4, (Object) null), InstrumentUtils.INSTRUMENT_VALUE_PLACEHOLDER, "", false, 4, (Object) null);
    }
}
