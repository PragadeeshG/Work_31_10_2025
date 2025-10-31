package com.test1;

public class PredictiveLinearProgression {
	private String progressionCode;
	private String progressionForm;
	private String vertexDefined;
	private String variableName;
	private String coefficientVariable;
	private String explanatoryVariable;
	private String polynomialExplanation;
	private Integer deltaSymbolId;
	private String predictionAlgorithm;
	private String dataSampler;
	private String entityState;

	public PredictiveLinearProgression() {

	}

	public PredictiveLinearProgression(String progressionCode, String progressionForm, String vertexDefined,
			String variableName, String coefficientVariable, String explanatoryVariable, String polynomialExplanation,
			Integer deltaSymbolId, String predictionAlgorithm, String dataSampler, String entityState) {
		super();
		this.progressionCode = progressionCode;
		this.progressionForm = progressionForm;
		this.vertexDefined = vertexDefined;
		this.variableName = variableName;
		this.coefficientVariable = coefficientVariable;
		this.explanatoryVariable = explanatoryVariable;
		this.polynomialExplanation = polynomialExplanation;
		this.deltaSymbolId = deltaSymbolId;
		this.predictionAlgorithm = predictionAlgorithm;
		this.dataSampler = dataSampler;
		this.entityState = entityState;
	}

	public String getProgressionCode() {
		return progressionCode;
	}

	public void setProgressionCode(String progressionCode) {
		this.progressionCode = progressionCode;
	}

	public String getProgressionForm() {
		return progressionForm;
	}

	public void setProgressionForm(String progressionForm) {
		this.progressionForm = progressionForm;
	}

	public String getVertexDefined() {
		return vertexDefined;
	}

	public void setVertexDefined(String vertexDefined) {
		this.vertexDefined = vertexDefined;
	}

	public String getVariableName() {
		return variableName;
	}

	public void setVariableName(String variableName) {
		this.variableName = variableName;
	}

	public String getCoefficientVariable() {
		return coefficientVariable;
	}

	public void setCoefficientVariable(String coefficientVariable) {
		this.coefficientVariable = coefficientVariable;
	}

	public String getExplanatoryVariable() {
		return explanatoryVariable;
	}

	public void setExplanatoryVariable(String explanatoryVariable) {
		this.explanatoryVariable = explanatoryVariable;
	}

	public String getPolynomialExplanation() {
		return polynomialExplanation;
	}

	public void setPolynomialExplanation(String polynomialExplanation) {
		this.polynomialExplanation = polynomialExplanation;
	}

	public Integer getDeltaSymbolId() {
		return deltaSymbolId;
	}

	public void setDeltaSymbolId(Integer deltaSymbolId) {
		this.deltaSymbolId = deltaSymbolId;
	}

	public String getPredictionAlgorithm() {
		return predictionAlgorithm;
	}

	public void setPredictionAlgorithm(String predictionAlgorithm) {
		this.predictionAlgorithm = predictionAlgorithm;
	}

	public String getDataSampler() {
		return dataSampler;
	}

	public void setDataSampler(String dataSampler) {
		this.dataSampler = dataSampler;
	}

	public String getEntityState() {
		return entityState;
	}

	public void setEntityState(String entityState) {
		this.entityState = entityState;
	}

}
