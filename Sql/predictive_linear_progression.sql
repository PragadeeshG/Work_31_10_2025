create table if not exists predictive_linear_progression(
progression_code varchar(255) not null,
progression_form varchar(255) null,
vertex_defined varchar(255) null,
variable_name varchar(255) null,
coefficient_variable varchar(255) null,
explanatory_variable varchar(255) null,
polynomial_explanation varchar(255) null,
delta_symbol_id Integer null,
prediction_algorithm varchar(255) null,
data_sampler varchar(255) null,
entity_state varchar(255) null,
constraint predictive_linear_progression_pk primary key(progression_code));